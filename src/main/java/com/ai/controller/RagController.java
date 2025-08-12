package com.ai.controller;

import com.ai.model.Models;
import com.ai.service.RagService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RagController {

  private final RagService ragService;

  @GetMapping("/rag")
  public Models rag(@RequestParam(value = "msg") String msg) {
    return ragService.rag(msg);
  }
}
