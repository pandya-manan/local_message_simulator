package com.manan.whatsapp.message.dto;

public class DeliveryResponse {

	private boolean success;
	private String status;
	private String description;

	public DeliveryResponse() {

	}

	public DeliveryResponse(boolean success, String status, String description) {
		super();
		this.success = success;
		this.status = status;
		this.description = description;
	}

	public String getStatus() {
		return this.status = status;
	}

	public boolean isSuccess() {
		return this.success;
	}
	
	public String getDescription()
	{
		return this.description;
	}
}
