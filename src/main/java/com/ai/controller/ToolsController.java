package com.ai.controller;

import com.ai.service.ToolsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ToolsController {

  private final ToolsService toolsService;

  @GetMapping("/tools")
  public String tools(@RequestParam String command) {
    return toolsService.tools(command);
  }
}
