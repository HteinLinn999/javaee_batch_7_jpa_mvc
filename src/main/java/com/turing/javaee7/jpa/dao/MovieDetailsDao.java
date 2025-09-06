package com.turing.javaee7.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.javaee7.jpa.model.entity.MovieDetails;

public interface MovieDetailsDao extends JpaRepository<MovieDetails, Long> {

}
