package com.turing.javaee7.jpa.common;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import com.turing.javaee7.jpa.controller.rest.common.ApiSuccessResponse;
import com.turing.javaee7.jpa.controller.rest.common.SuccessCode;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class ApiUtil {
	public <T> ResponseEntity<ApiSuccessResponse<T>> buildSuccessResponse(
			HttpStatus httpStatus,
			String code, 
			String message, 
			T body)
	{
		log.info("Inside the ApiUtil :"+httpStatus);
		
		ApiSuccessResponse<T> response = new ApiSuccessResponse<T>(httpStatus,SuccessCode.SUCCESS.toString(),message, body);
		log.info("Response :"+response);
		 return new ResponseEntity<ApiSuccessResponse<T>>(
	  		      response, new HttpHeaders(), response.getStatus());
	}
}
