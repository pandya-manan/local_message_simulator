package com.manan.whatsapp.message.dto;

public class ApiErrorResponse {
	
	private boolean success;
	private String status;
	private String description;
	public ApiErrorResponse(boolean success, String status, String description) {
		super();
		this.success = success;
		this.status = status;
		this.description = description;
	}
	public ApiErrorResponse() {
		
	}
	
	
	

}
