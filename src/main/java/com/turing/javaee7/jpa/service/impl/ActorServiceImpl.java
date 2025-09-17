package com.turing.javaee7.jpa.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.javaee7.jpa.common.Mapper;
import com.turing.javaee7.jpa.dao.ActorDao;
import com.turing.javaee7.jpa.dto.ActorDTO;
import com.turing.javaee7.jpa.model.entity.Actor;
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

}
