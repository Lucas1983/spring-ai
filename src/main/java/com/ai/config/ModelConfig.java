package com.ai.config;

import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelConfig {

	@Bean
	ChatClient openAiChatClient(OpenAiChatModel openAiChatModel) {
		return ChatClient.builder(openAiChatModel).build();
	}

	@Bean
	ChatClient anthropicChatClient(AnthropicChatModel anthropicChatModel) {
		return ChatClient.builder(anthropicChatModel).build();
	}
}
