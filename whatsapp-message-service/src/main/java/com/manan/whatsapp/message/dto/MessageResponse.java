package com.manan.whatsapp.message.dto;

public class MessageResponse {
	
	private String status;
	private String message;
	public MessageResponse() {
		
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public MessageResponse(String status, String message) {
		super();
		this.status = status;
		this.message = message;
	}
	@Override
	public String toString() {
		return "MessageResponse [status=" + status + ", message=" + message + "]";
	}
	
	

}
