package org.ds.sta.aiservice.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.deepseek.DeepSeekChatModel;
import org.springframework.ai.deepseek.DeepSeekChatOptions;
import org.springframework.ai.deepseek.api.DeepSeekApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class DeepSeekConfig {

    @Value("${spring.ai.deepseek.api-key}")
    private String apiKey;

    @Value("${spring.ai.deepseek.base-url:https://api.deepseek.com/v1}")
    private String baseUrl;
    
    @Value("${spring.ai.deepseek.chat.model:deepseek-chat}")
    private String chatModel;

    @Bean("deepSeekApi")
    public DeepSeekApi deepSeekApi(RestClient.Builder restClientBuilder) {
        // Safe URL sanitisation
        String sanitizedUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        
        return DeepSeekApi.builder()
                .baseUrl(sanitizedUrl)
                .apiKey(apiKey)
                .restClientBuilder(restClientBuilder) 
                .build();
    }

    @Bean("deepSeekChatModel")
    public DeepSeekChatModel deepSeekChatModel(DeepSeekApi deepSeekApi) {
        DeepSeekChatOptions options = DeepSeekChatOptions.builder()
                .model(chatModel)
        		.temperature(0.7)
        		.maxTokens(200)
        		.topP(.95)
        		.topK(1)
        		.presencePenalty(.25)
                .build();

        return DeepSeekChatModel.builder()
                .deepSeekApi(deepSeekApi)
                .defaultOptions(options)
                .build();
    }

    @Bean("deepSeekChatClient")
    public ChatClient deepSeekChatClient(DeepSeekChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }
}
