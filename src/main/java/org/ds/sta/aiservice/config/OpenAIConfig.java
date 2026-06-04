package org.ds.sta.aiservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAIConfig {

	@Value("${spring.ai.openai.api-key}")
	private String apiKey;
	
	@Value("${spring.ai.openai.model}")
	private String model;

	@Bean("openAiChatModel")
	OpenAiChatModel openAiChatModel() {
		var options = OpenAiChatOptions.builder()
				.model(model).build();
		return OpenAiChatModel.builder().options(options)
				.build();
	}

	@Bean("defaultOpenAIChatClient")
	ChatClient defaultOpenAIChatClient(OpenAiChatModel chatModel) {
		return ChatClient.builder(chatModel).build();
	}

}
