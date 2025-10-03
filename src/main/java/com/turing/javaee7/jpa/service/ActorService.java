package com.turing.javaee7.jpa.service;

import java.util.List;

import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.ActorDTO;

public interface ActorService {

	List<ActorDTO> getAllActors();
	 public ActorDTO getActorById(Long actorId)throws NotFoundException;
	 public ActorDTO saveActor(ActorDTO actorDto);
	 public ActorDTO updateActor(ActorDTO actoorDto)throws NotFoundException;
	 public ActorDTO deleteActorById(Long actorId)throws NotFoundException;
}
