package com.turing.javaee7.jpa.controller.rest.api.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RestController;

import com.turing.javaee7.jpa.common.ApiUtil;
import com.turing.javaee7.jpa.controller.rest.api.ActorApi;
import com.turing.javaee7.jpa.controller.rest.common.ApiSuccessResponse;
import com.turing.javaee7.jpa.controller.rest.common.SuccessCode;
import com.turing.javaee7.jpa.controller.rest.exception.BeanValidationException;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.ActorDTO;
import com.turing.javaee7.jpa.service.ActorService;

import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
public class ActorApiController implements ActorApi {

	@Autowired
	ActorService actorService;

	@Autowired
	ApiUtil apiUtil;

	@Override
	public ResponseEntity<ApiSuccessResponse<List<ActorDTO>>> getAllActors() {

		List<ActorDTO> actors = this.actorService.getAllActors();

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get All Actors", actors);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDTO>> getActorById(Long actorId) throws NotFoundException {
		ActorDTO actorDto = this.actorService.getActorById(actorId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get Actor By Id", actorDto);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDTO>> createActor(@Valid @RequestBody ActorDTO actorDTO,
			BindingResult bindingResult) throws BeanValidationException {

		log.info("ActorDTO in controller :{}", actorDTO);

		if (bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		} else {
			ActorDTO savedActor = this.actorService.saveActor(actorDTO);
			return apiUtil.buildSuccessResponse(HttpStatus.CREATED, SuccessCode.SUCCESS.toString(), "Save Actor",
					savedActor);

		}

	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDTO>> updateActor(Long actorId, @Valid @RequestBody ActorDTO actorDto,
			BindingResult bindingResult) throws NotFoundException, BeanValidationException {
		if (bindingResult.hasErrors()) {
			throw new BeanValidationException(bindingResult.getAllErrors());
		} else {
			actorDto.setId(actorId);
			ActorDTO updatedActor = this.actorService.updateActor(actorDto);
			return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Update Actor",
					updatedActor);
		}
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDTO>> deleteActorById(Long actorId) throws NotFoundException {
		ActorDTO toDeleteActorDto = this.actorService.deleteActorById(actorId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(),
				"Delete Actor By Id", toDeleteActorDto);
	}

}
