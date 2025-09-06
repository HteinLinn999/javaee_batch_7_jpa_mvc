package com.turing.javaee7.jpa.dao;

import java.util.List;

import com.querydsl.core.Tuple;
import com.turing.javaee7.jpa.dto.CountAndGenreDTO;
import com.turing.javaee7.jpa.model.entity.Movie;

public interface MovieDao {

	List<Movie>  findByYear(Long year);
	List<Movie> findByYearAndGenre(Long year, String genre);
	List<Movie> findMovieWithActor(String fullName);
	List<Movie> findMovieOrderByYear();
	List<CountAndGenreDTO> findMovieGroupByGenre();
	List<Tuple> getAllMoviesWithIdName();
	
	Movie getFirstMovieByGenre(String genre);
	List<Movie> findMovieWithGenreSubQuery(String genre);
	List<Movie> findMoviesWithTitleDynamicQuery(List<String> titles);
	
	
	
}
