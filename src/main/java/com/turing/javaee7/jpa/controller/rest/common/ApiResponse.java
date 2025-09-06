package com.turing.javaee7.jpa.controller.rest.common;

import org.springframework.http.HttpStatusCode;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiResponse {

	private HttpStatusCode  status;
	private String code;
	private String message;
	
	
	public ApiResponse(HttpStatusCode status, String code, String message) {
		super();
		this.status = status;
		this.code = code;
		this.message = message;
	}
}
