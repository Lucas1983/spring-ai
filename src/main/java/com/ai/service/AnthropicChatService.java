package com.ai.service;

import java.util.Map;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AnthropicChatService {

  private static final String PROMPT = "Tell me something about {topic}";

  @Autowired
  @Qualifier("anthropicChatClient")
  private ChatClient chatClient;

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
