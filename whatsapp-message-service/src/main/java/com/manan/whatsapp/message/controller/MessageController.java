package com.manan.whatsapp.message.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manan.whatsapp.message.dto.DeliveryResponse;
import com.manan.whatsapp.message.dto.MessageRequest;
import com.manan.whatsapp.message.service.MessageService;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

	private final MessageService messageService;

	public MessageController(MessageService messageService) {
		this.messageService = messageService;
	}

	@PostMapping
	public DeliveryResponse sendMessage(@RequestBody MessageRequest messageRequest) {
		return messageService.processMessage(messageRequest);
	}
}
