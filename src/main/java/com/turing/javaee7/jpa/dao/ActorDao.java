package com.turing.javaee7.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.javaee7.jpa.model.entity.Actor;

public interface ActorDao extends JpaRepository<Actor, Long> {

}
