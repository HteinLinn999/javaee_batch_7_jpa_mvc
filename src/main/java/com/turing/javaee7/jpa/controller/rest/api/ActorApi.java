package com.turing.javaee7.jpa.controller.rest.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.turing.javaee7.jpa.controller.rest.common.ApiSuccessResponse;
import com.turing.javaee7.jpa.controller.rest.exception.BeanValidationException;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.ActorDTO;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;

@RequestMapping("/api/actors")
public interface ActorApi {

	@GetMapping
	public ResponseEntity<ApiSuccessResponse<List<ActorDTO>>> getAllActors();
	
	@GetMapping("/{actorId}")
	public ResponseEntity<ApiSuccessResponse<ActorDTO>> getActorById(@PathVariable Long actorId)throws NotFoundException;

	@PostMapping
	ResponseEntity<ApiSuccessResponse<ActorDTO>> createActor(@Valid @RequestBody ActorDTO actorDTO , BindingResult result)throws BeanValidationException;
	
	@PatchMapping(value="/{actorId}")
	ResponseEntity<ApiSuccessResponse<ActorDTO>> updateActor(@PathVariable Long actorId, 
					@Valid @RequestBody ActorDTO  actorDto,BindingResult bindingResult)throws NotFoundException,BeanValidationException;
	
	@DeleteMapping(value = "/{actorId}")
	ResponseEntity<ApiSuccessResponse<ActorDTO>> deleteActorById(@PathVariable Long actorId) throws NotFoundException ;
	
}
