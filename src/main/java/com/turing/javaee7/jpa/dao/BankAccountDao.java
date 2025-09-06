package com.turing.javaee7.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.javaee7.jpa.model.entity.BankAccount;

public interface BankAccountDao extends JpaRepository<BankAccount, Long> {
	

}
