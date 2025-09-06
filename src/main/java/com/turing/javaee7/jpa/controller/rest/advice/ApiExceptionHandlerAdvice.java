package com.turing.javaee7.jpa.controller.rest.advice;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.turing.javaee7.jpa.controller.rest.common.ApiErrorResponse;
import com.turing.javaee7.jpa.controller.rest.common.ErrorCode;
import com.turing.javaee7.jpa.controller.rest.exception.BeanValidationException;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class ApiExceptionHandlerAdvice {

	@ResponseStatus(HttpStatus.NOT_FOUND)//404
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<Object> handleNotFoundException(NotFoundException nfe) {
		log.error("Not Found Exception: {}", nfe.getMessage());
	
		String error= nfe.getMessage();
		ApiErrorResponse apiError = new ApiErrorResponse(HttpStatus.NOT_FOUND, 
				ErrorCode.INVALID_BOOK_ID.name(), nfe.getMessage(), error);
		
		return new ResponseEntity<Object>(
				apiError,new HttpHeaders(), apiError.getStatus());
	}

	@ResponseStatus(HttpStatus.BAD_REQUEST)//400
	@ExceptionHandler(BeanValidationException.class)
	public ResponseEntity<Object> handleBeanValidationError(BeanValidationException be) {
		log.error("Bad Request Exception: {}", be.getMessage());
	
	
		log.info("Bean Validation Error: {}");
		
		List<String> errorMessage = new ArrayList<>();
		//var is ObjectError
		for (ObjectError objectError : be.getErrors()) {
			errorMessage.add(objectError.getDefaultMessage());
		}
		
		
		ApiErrorResponse apiError = new ApiErrorResponse(HttpStatus.BAD_REQUEST, 
				ErrorCode.BEAN_VALIDATION_ERROR.toString(), 
				be.getMessage(), 
				errorMessage);
		
		return new ResponseEntity<Object>(
				apiError,new HttpHeaders(), apiError.getStatus());
	}

}
