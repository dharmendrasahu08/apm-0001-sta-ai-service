package org.ds.sta.aiservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.google.genai.Client;

@Configuration
public class GoogleGenAIConfig {
	
	@Value("${spring.ai.google.genai.api-key}")
	private String apiKey;

	@Value("${spring.ai.google.genai.chat.model}")
	private String model;

	@Bean("googleGenAIChatModel")
	public GoogleGenAiChatModel googleGenAiChatModel() {
		// Create the GenAI client with API key
		Client genAiClient = Client.builder().apiKey(apiKey).build();

		// Configure chat options
		GoogleGenAiChatOptions options = GoogleGenAiChatOptions.builder()
				//.model("gemini-2.0-flash") // Use model name as
				.model(model)																					// String
				.temperature(0.7).maxOutputTokens(1000).build();

		// Use BUILDER pattern, not constructor
		return GoogleGenAiChatModel.builder().genAiClient(genAiClient).defaultOptions(options).build();
	}
	
	@Bean("googleGenAIChatClient")
	ChatClient googleGenAIChatClient(GoogleGenAiChatModel googleGenAIChatModel) {
		return ChatClient.builder(googleGenAIChatModel).build();
	}
}
