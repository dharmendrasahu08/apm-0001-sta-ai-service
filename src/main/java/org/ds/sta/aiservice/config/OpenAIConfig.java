package org.ds.sta.aiservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenAIConfig {
	
	@Bean(name = "defaultOpenAIChatClient")
	ChatClient defaultChatClient(ChatClient.Builder chatclientBuilder) {
		return chatclientBuilder.build();
	}

}
