package com.turing.javaee7.jpa.controller.rest.common;

import java.util.Date;

import org.springframework.http.HttpStatusCode;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiResponse {

	private HttpStatusCode  status;
	private String code;
	private String message;
	private Date responseAt;
	
	
	public ApiResponse(HttpStatusCode status, String code, String message) {
		super();
		this.status = status;
		this.code = code;
		this.message = message;
		this.responseAt=new Date();
	}
}
