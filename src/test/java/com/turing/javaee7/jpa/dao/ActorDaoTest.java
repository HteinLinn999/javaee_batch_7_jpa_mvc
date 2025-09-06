package com.turing.javaee7.jpa.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import lombok.extern.slf4j.Slf4j;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.turing.javaee7.jpa.model.entity.Actor;
import com.turing.javaee7.jpa.model.entity.Gender;
import com.turing.javaee7.jpa.model.entity.Name;

@Slf4j
@SpringBootTest
public class ActorDaoTest {

	@Autowired
	ActorDao actorDao;
	
	
	//@Test
	public void  testInsertActor() {
		
		Actor actor = new Actor();
		//Name name=new Name();
		
		//name.setFirstName("FirstName");
		//name.setLastName("LastName");
		//actor.setName(name);
		
		actor.setFirstName("Baw");
		actor.setLastName("Gyi");
		actor.setGender(Gender.FEMALE);
		Date birthDate= new GregorianCalendar(1982,9,11).getTime();
		actor.setBirthday(birthDate);		
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//		Date birthDate = sdf.parse("1975-10-05");
//		actor.setBirthday(birthDate);
		this.actorDao.save(actor);
		
		assertNotNull(actor.getId());		
		log.info("Actor :"+actor);		
	}
	
	@Test
	public void updateBirthdate() {
		
		Optional<Actor>  actorResult = this.actorDao.findById(4L);
		Actor actor =actorResult.get();
		
		Date birthDate= new GregorianCalendar(1983,4,14).getTime();
		actor.setBirthday(birthDate);
		
//		Name name=new Name();
//		name.setFirstName("Toe");
//		name.setLastName("Gyi");
//		actor.setName(name);
		
		this.actorDao.save(actor);
	}
	
	@Test
	public void testFormulaFullName() {
		 Optional<Actor> actor = this.actorDao.findById(3L);
		 log.info("Full Name:"+actor.get().getFirstName());
		 log.info("Age :"+actor.get().getAge());
		 
		 assertEquals("FirstName LastName", actor.get().getFullName());
		// assertEquals(49, actor.get().getAge());
	}
	
}
