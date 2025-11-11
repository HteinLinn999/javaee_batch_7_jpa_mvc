package com.turing.javaee7.jpa.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.javaee7.jpa.dto.UserDto;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class AuthTest {

	@Autowired
	AuthService authService;
	
	
	@Test
	public void testAddUser() {
	
		UserDto userDto=new UserDto();
		userDto.setUsername("user");
		userDto.setPassword("user");
		
		try {
			authService.register(userDto);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
