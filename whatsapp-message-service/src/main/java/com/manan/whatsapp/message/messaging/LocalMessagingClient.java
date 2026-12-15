
package com.manan.whatsapp.message.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.manan.whatsapp.message.dto.DeliveryResponse;

@Component
public class LocalMessagingClient implements MessagingClient {

	private static final Logger logger = LoggerFactory.getLogger(LocalMessagingClient.class);

	@Override
	public DeliveryResponse sendMessage(String message) {

		try {
			logger.info("Local message simulation started");

			System.out.println("Simulated Message: " + message);

			logger.info("Local message simulation completed");

			return new DeliveryResponse(true, "SUCCESS", "Message processed by local simulator");

		} catch (Exception e) {

			logger.error("Local message simulation failed", e);

			return new DeliveryResponse(false, "FAILED", "Unable to process message");
		}
	}
}
