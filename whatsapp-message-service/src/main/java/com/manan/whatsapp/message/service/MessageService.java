package com.manan.whatsapp.message.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.manan.whatsapp.message.dto.DeliveryResponse;
import com.manan.whatsapp.message.dto.MessageRequest;
import com.manan.whatsapp.message.messaging.MessagingClient;

@Service
public class MessageService {

	private static final Logger logger = LoggerFactory.getLogger(MessageService.class);

	private MessagingClient messagingClient;

	public MessageService(MessagingClient messagingClient) {
		this.messagingClient = messagingClient;
	}

	public DeliveryResponse processMessage(MessageRequest request) {

		logger.info("Message request received");

		DeliveryResponse response = messagingClient.sendMessage(request.message());

		if (!response.isSuccess()) {
			throw new RuntimeException("Message processing failed");
		}

		logger.info("Message processing completed successfully");

		return response;
	}

}
