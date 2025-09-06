package com.turing.javaee7.jpa.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MoneyTransferServiceTest {

	@Autowired
	private MoneyTransferService moneyTransferService;
	
	@Test
	public void moneyTransferTest() {
	
		
	
		try {
			this.moneyTransferService.sendMoney(1L, 2L, 500);
			log.info("Money transfer test executed successfully.");
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Error during money transfer test: ", e);
		}
	}
}
