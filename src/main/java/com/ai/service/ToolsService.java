package com.ai.service;

import com.ai.tools.DateTimeTools;
import com.ai.tools.WeatherTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ToolsService {

  private final ChatClient chatClient;
  private final WeatherTools weatherTools;
  private final DateTimeTools dateTimeTools;

  public ToolsService(
      ChatClient.Builder builder, WeatherTools weatherTools, DateTimeTools dateTimeTools) {
    this.chatClient = builder.build();
    this.weatherTools = weatherTools;
    this.dateTimeTools = dateTimeTools;
  }

  public String tools(String command) {

    return chatClient.prompt().user(command).tools(dateTimeTools, weatherTools).call().content();
  }
}
