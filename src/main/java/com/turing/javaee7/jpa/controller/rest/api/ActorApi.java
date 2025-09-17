package com.turing.javaee7.jpa.controller.rest.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.turing.javaee7.jpa.controller.rest.common.ApiSuccessResponse;

import com.turing.javaee7.jpa.dto.ActorDTO;

@RequestMapping("/api/actors")
public interface ActorApi {

	@GetMapping
	public ResponseEntity<ApiSuccessResponse<List<ActorDTO>>> getAllActors();
}
