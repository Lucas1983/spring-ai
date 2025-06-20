package com.ai.controller;

import com.ai.service.JokeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class JokeController {

  private final JokeService jokeService;

  // Example endpoint (to be implemented):
  @GetMapping("/joke")
  public String getJoke(@RequestParam(value = "topic") String topic) {
    return jokeService.tellJoke(topic);
  }
}
