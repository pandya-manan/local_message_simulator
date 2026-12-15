package com.manan.whatsapp.message.messaging;

import com.manan.whatsapp.message.dto.DeliveryResponse;

public interface MessagingClient {

	DeliveryResponse sendMessage(String message);
}
