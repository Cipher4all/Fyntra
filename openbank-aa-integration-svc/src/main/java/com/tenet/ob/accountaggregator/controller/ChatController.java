package com.tenet.ob.accountaggregator.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tenet.ob.accountaggregator.dto.ChatRequest;
import com.tenet.ob.accountaggregator.dto.ChatResponse;
import com.tenet.ob.accountaggregator.service.ChatService;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

	private final ChatService chatService;
	
	public ChatController(ChatService chatService) {
		super();
		this.chatService = chatService;
	}

	@PostMapping
	public ChatResponse chat(@RequestBody ChatRequest chatRequest) {
		String reply = chatService.processMessage(chatRequest.getMessage());
		return new ChatResponse(reply);
	}
}
