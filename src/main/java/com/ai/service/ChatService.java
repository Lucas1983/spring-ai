package com.ai.service;

import java.util.Map;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {

  private static final String PROMPT = "Tell me something about {topic}";
  private final ChatClient chatClient;

  public ChatService(ChatClient.Builder builder) {
    this.chatClient = builder.build();
  }

  public String chat(String topic) {

    PromptTemplate promptTemplate = PromptTemplate.builder().template(PROMPT).build();
    Prompt prompt = promptTemplate.create(Map.of("topic", topic));

    return chatClient.prompt(prompt).call().content();
  }

  public Flux<String> chatStream(String topic) {
	PromptTemplate promptTemplate = PromptTemplate.builder().template(PROMPT).build();
	Prompt prompt = promptTemplate.create(Map.of("topic", topic));

	return chatClient.prompt(prompt).stream().content();
  }
}
