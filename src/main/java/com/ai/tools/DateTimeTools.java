package com.ai.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.time.ZoneId;

@Service
public class DateTimeTools {

  @Tool(description = "Get the current date and time in the user's timezone")
  public String getCurrentDateTime() {
    return java.time.LocalDateTime.now(ZoneId.systemDefault()).toString();
  }
}
