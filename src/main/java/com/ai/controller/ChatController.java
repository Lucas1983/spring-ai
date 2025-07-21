package com.ai.controller;

import com.ai.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
public class ChatController {

  private final ChatService chatService;

  @GetMapping("/chat")
  public String chat(@RequestParam(value = "topic") String topic) {
    return chatService.chat(topic);
  }

  @GetMapping("/chat-stream")
  public Flux<String> chatStream(@RequestParam(value = "topic") String topic) {
    return chatService.chatStream(topic);
  }
}
