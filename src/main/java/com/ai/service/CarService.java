package com.ai.service;

import java.util.List;
import java.util.Map;

import com.ai.model.Car;
import com.ai.model.Cars;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

@Service
public class CarService {

  private static final String PROMPT = "I need a list of most popular cars of type {topic}";
  private final ChatClient chatClient;

  public CarService(ChatClient.Builder builder) {
    this.chatClient = builder.build();
  }

  public Cars chat(String topic) {

    PromptTemplate promptTemplate = PromptTemplate.builder().template(PROMPT).build();
    Prompt prompt = promptTemplate.create(Map.of("topic", topic));

    return chatClient.prompt(prompt)
		    .call()
		    .entity(Cars.class);
  }
}
