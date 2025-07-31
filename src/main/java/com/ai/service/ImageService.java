package com.ai.service;

import java.util.Map;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.image.*;
import org.springframework.stereotype.Service;

@Service
public class ImageService {

  private static final String PROMPT = "Generate me an image about {topic}";

  private final ImageModel chatClient;

  public ImageService(ImageModel model) {
    this.chatClient = model;
  }

  public String chat(String topic) {

    PromptTemplate promptTemplate = PromptTemplate.builder().template(PROMPT).build();
    Prompt prompt = promptTemplate.create(Map.of("topic", topic));

    ImageOptions imageOptions =
        ImageOptionsBuilder.builder()
            .model("dall-e-3")
            .width(1024)
            .height(1024)
            .style("natural")
            .build();

    ImagePrompt imagePrompt = new ImagePrompt(prompt.getUserMessage().getText(), imageOptions);
    ImageResponse imageResponse = chatClient.call(imagePrompt);
    return imageResponse.getResult().getOutput().getUrl();
  }
}
