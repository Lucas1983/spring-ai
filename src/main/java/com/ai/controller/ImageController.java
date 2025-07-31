package com.ai.controller;

import com.ai.service.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ImageController {

  private final ImageService imageService;

  @GetMapping("/image")
  public String chat(@RequestParam(value = "topic") String topic) {
    return imageService.chat(topic);
  }
}
