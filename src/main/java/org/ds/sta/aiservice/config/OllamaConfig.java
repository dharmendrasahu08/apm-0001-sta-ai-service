package org.ds.sta.aiservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OllamaConfig {
	
	@Bean(name = "ollamaChatClient")
    ChatClient ollamaChatClient(OllamaChatModel ollamaChatModel) {
		ChatClient.Builder chatClientBuilder = ChatClient.builder(ollamaChatModel);
		return chatClientBuilder.build();
	}

}
