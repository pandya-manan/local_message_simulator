package com.manan.whatsapp.message.dto;

public record MessageRequest(String message) {

	public String message() {
		return message;
	}
	
	
}
