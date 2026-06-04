package org.ds.sta.aiservice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("chat")
@Slf4j
public class GoogleGenAIController {
		
	private ChatClient googleGenAIChatClient;
	
	public GoogleGenAIController(@Qualifier("googleGenAIChatClient") ChatClient googleGenAIChatClient) {
		this.googleGenAIChatClient = googleGenAIChatClient;
	}
	
	@GetMapping("/googleGenAI")
	public String getChatResponse(@RequestParam("message") String message) {
		log.info("getChatResponse execution started: message {}:",message);
		return googleGenAIChatClient.prompt(message).call().content();
	}

}
