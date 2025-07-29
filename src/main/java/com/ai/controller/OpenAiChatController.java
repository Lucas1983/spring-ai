package com.ai.controller;

import com.ai.service.OpenAiChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping( "/openai")
@RequiredArgsConstructor
public class OpenAiChatController {

  private final OpenAiChatService openAiChatService;

  @GetMapping("/chat")
  public String chat(@RequestParam(value = "topic") String topic) {
    return openAiChatService.chat(topic);
  }

  @GetMapping("/chat-stream")
  public Flux<String> chatStream(@RequestParam(value = "topic") String topic) {
    return openAiChatService.chatStream(topic);
  }
}
