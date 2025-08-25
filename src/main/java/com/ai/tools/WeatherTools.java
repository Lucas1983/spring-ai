package com.ai.tools;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class WeatherTools {

  private final RestClient restClient = RestClient.create();

  @Tool(description = "Get the current weather for a given city and optional 2-letter country code. Returns temperature (°C), windspeed (km/h) and a short description.")
  public String getCurrentWeather(String city, @Nullable String country) {
    if (!StringUtils.hasText(city)) {
      return "City name must be provided.";
    }

    try {
      // 1) Geocoding: Resolve city (+ optional country) to coordinates
      String encodedCity = URLEncoder.encode(city.trim(), StandardCharsets.UTF_8);
      StringBuilder geoUrl = new StringBuilder("https://geocoding-api.open-meteo.com/v1/search?count=1&name=")
          .append(encodedCity);
      if (StringUtils.hasText(country)) {
        String encodedCountry = URLEncoder.encode(country.trim(), StandardCharsets.UTF_8);
        geoUrl.append("&country=").append(encodedCountry);
      }

      Map<?, ?> geoResponse = restClient.get().uri(geoUrl.toString()).retrieve().body(Map.class);
      if (geoResponse == null || !geoResponse.containsKey("results")) {
        return "No geocoding results found for '" + city + (StringUtils.hasText(country) ? (", " + country) : "") + "'.";
      }

      Object resultsObj = geoResponse.get("results");
      if (!(resultsObj instanceof List<?> results) || results.isEmpty()) {
        return "No geocoding results found for '" + city + (StringUtils.hasText(country) ? (", " + country) : "") + "'.";
      }

      Object first = results.get(0);
      if (!(first instanceof Map<?, ?> firstMap)) {
        return "Unexpected geocoding response format.";
      }

      Object latObj = firstMap.get("latitude");
      Object lonObj = firstMap.get("longitude");
      Object nameObj = firstMap.get("name");
      Object countryCodeObj = firstMap.get("country_code");

      if (latObj == null || lonObj == null) {
        return "Could not resolve coordinates for '" + city + (StringUtils.hasText(country) ? (", " + country) : "") + "'.";
      }

      double latitude = toDouble(latObj);
      double longitude = toDouble(lonObj);
      String resolvedName = nameObj != null ? String.valueOf(nameObj) : city;
      String resolvedCountry = countryCodeObj != null ? String.valueOf(countryCodeObj) : (country != null ? country : "");

      // 2) Weather: Fetch current weather for coordinates
      String weatherUrl = "https://api.open-meteo.com/v1/forecast?current_weather=true&latitude=" + latitude + "&longitude=" + longitude + "&windspeed_unit=kmh";
      Map<?, ?> weatherResponse = restClient.get().uri(weatherUrl).retrieve().body(Map.class);

      if (weatherResponse == null || !weatherResponse.containsKey("current_weather")) {
        return "No current weather available for " + resolvedName + formatCountry(resolvedCountry) + ".";
      }

      Object currentObj = weatherResponse.get("current_weather");
      if (!(currentObj instanceof Map<?, ?> current)) {
        return "Unexpected weather response format.";
      }

      Double temperature = current.get("temperature") instanceof Number n ? ((Number) n).doubleValue() : null;
      Double windspeed = current.get("windspeed") instanceof Number n2 ? ((Number) n2).doubleValue() : null;
      Object descriptionCode = current.get("weathercode");

      String description = mapWeatherCode(descriptionCode instanceof Number wn ? wn.intValue() : -1);

      StringBuilder sb = new StringBuilder();
      sb.append("Current weather in ").append(resolvedName).append(formatCountry(resolvedCountry)).append(": ");
      if (temperature != null) sb.append(String.format("%.1f°C", temperature));
      if (windspeed != null) sb.append(", wind ").append(String.format("%.0f km/h", windspeed));
      if (StringUtils.hasText(description)) sb.append(", ").append(description);

      return sb.toString();
    } catch (Exception ex) {
      return "Failed to fetch weather: " + ex.getMessage();
    }
  }

  private static double toDouble(Object o) {
    if (o instanceof Number n) return n.doubleValue();
    return Double.parseDouble(String.valueOf(o));
  }

  private static String formatCountry(String country) {
    if (!StringUtils.hasText(country)) return "";
    return ", " + country;
  }

  // Mapping of Open-Meteo WMO weather codes to brief text
  private static String mapWeatherCode(int code) {
    return switch (code) {
      case 0 -> "Clear sky";
      case 1, 2, 3 -> "Mainly clear/partly cloudy/overcast";
      case 45, 48 -> "Fog";
      case 51, 53, 55 -> "Drizzle";
      case 56, 57 -> "Freezing drizzle";
      case 61, 63, 65 -> "Rain";
      case 66, 67 -> "Freezing rain";
      case 71, 73, 75 -> "Snowfall";
      case 77 -> "Snow grains";
      case 80, 81, 82 -> "Rain showers";
      case 85, 86 -> "Snow showers";
      case 95 -> "Thunderstorm";
      case 96, 99 -> "Thunderstorm with hail";
      default -> "";
    };
  }
}
