package org.ds.sta.aiservice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("chat")
@Slf4j
public class OpenAIChatController {

	@Value("${spring.application.name}")
	private String appInfo;
	
	private ChatClient defaultOpenAIChatClient;
	
	public OpenAIChatController(@Qualifier("defaultOpenAIChatClient") ChatClient defaultOpenAIChatClient) {
		this.defaultOpenAIChatClient = defaultOpenAIChatClient;
	}

	@GetMapping("/openai")
	public String getChatResponse(@RequestParam("message") String message) {
		log.info("getChatResponse execution started: message {}:",message);
		return defaultOpenAIChatClient.prompt(message).call().content();
	}
	@GetMapping("/info")
	public String serviceInfo() {
		String javaVersion = System.getProperty("java.version");
		log.info("serviceInfo execution started {},{}",appInfo,javaVersion);
		return appInfo +",java version:"+javaVersion;
		
	}
}
