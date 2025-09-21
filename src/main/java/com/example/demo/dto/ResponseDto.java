package com.example.demo.dto;

import java.time.LocalDateTime;

public class ResponseDto {
	private int status;
	private LocalDateTime timestamp;
	private String message;
	private Object data;
	
	public ResponseDto(int status, LocalDateTime timestamp, String message, Object data) {
		super();
		this.status = status;
		this.timestamp = timestamp;
		this.message = message;
		this.data = data;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public Object getData() {
		return data;
	}
	public void setData(Object data) {
		this.data = data;
	}
	
	
}
