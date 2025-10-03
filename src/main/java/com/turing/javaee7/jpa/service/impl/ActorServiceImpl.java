package com.turing.javaee7.jpa.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.javaee7.jpa.common.Mapper;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dao.ActorDao;
import com.turing.javaee7.jpa.dto.ActorDTO;
import com.turing.javaee7.jpa.model.entity.Actor;
import com.turing.javaee7.jpa.model.entity.Gender;
import com.turing.javaee7.jpa.service.ActorService;

import lombok.extern.slf4j.Slf4j;


@Slf4j
@Service
public class ActorServiceImpl implements ActorService {

	@Autowired
	ActorDao actorDao;
	
	@Autowired
	Mapper mapper;
	
	@Override
	public List<ActorDTO> getAllActors() {
		
		//ကိုယ့်ဘာသာ မေ့မှာစိုးလို့ရေးတာ,   DB ကတော့ entity ပဲ ပြန်လာမယ်
		//သူ့ကို DTO ပြောင်းပေးရမယ် , တို့ရေးထားတဲ့ Mapper ကို သုံးပြီးပြောင်းမယ်
		List<Actor> actors = this.actorDao.findAll();		
		
		return this.mapper.mapList(actors, ActorDTO.class);
	}

	@Override
	public ActorDTO getActorById(Long actorId) throws NotFoundException {

		Optional<Actor>  actorResult= this.actorDao.findById(actorId);
		if(actorResult.isPresent()) {
			ActorDTO actorDto = this.mapper.map(actorResult.get(),ActorDTO.class);
			return actorDto;
		}else {
			throw new NotFoundException("Actor  with id "+ actorId +"not found");
		}
	}

		@Override
		public ActorDTO saveActor(ActorDTO actorDto) {
			log.info("Save actor");
			Actor actor= this.mapper.map(actorDto,Actor.class);
			if (actorDto.getGender() != null) {
			    actor.setGender(Gender.valueOf(actorDto.getGender().toUpperCase()));
			}
			this.actorDao.save(actor);
			ActorDTO savedActor = mapper.map(actor, ActorDTO.class);
			
			return savedActor;
		}

		@Override
		public ActorDTO updateActor(ActorDTO actorDto) throws NotFoundException{
			Optional<Actor>  actorResult= this.actorDao.findById(actorDto.getId());
			if(actorResult.isPresent()) {
				Actor actorToUpdate = actorResult.get();
				actorToUpdate.setFirstName(actorDto.getFirstName());
				actorToUpdate.setLastName(actorDto.getLastName());
				actorToUpdate.setBirthday(actorDto.getBirthday());
				actorToUpdate.setGender(Gender.valueOf(actorDto.getGender().toUpperCase()));
				
				this.actorDao.save(actorToUpdate);
				
				ActorDTO updadtedActorDto = this.mapper.map(actorToUpdate,ActorDTO.class);
				return updadtedActorDto;
			}else {
				throw new NotFoundException("Actor  with id "+ actorDto.getId() +"not found");
			}
		}

		@Override
		public ActorDTO deleteActorById(Long actorId) throws NotFoundException {
			Optional<Actor>  actorResult= this.actorDao.findById(actorId);
			if(actorResult.isPresent()) {
				Actor actorToDelete = actorResult.get();
				
				ActorDTO deletedActorDto = this.mapper.map(actorToDelete,ActorDTO.class);
				this.actorDao.delete(actorToDelete);
				return deletedActorDto;
			}else {
				throw new NotFoundException("Actor  with id "+ actorId +"not found");
			}
		} 

	
}
