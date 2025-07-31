package com.ai.controller;

import com.ai.service.SpeachService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SpeachController {

  private final SpeachService speachService;

  @GetMapping("/speach")
  public ResponseEntity<byte[]> speach() {
    return speachService.speach();
  }
}
