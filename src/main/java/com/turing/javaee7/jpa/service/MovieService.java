package com.turing.javaee7.jpa.service;

import java.util.List;

import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.ActorDTO;
import com.turing.javaee7.jpa.dto.MovieDTO;

public interface MovieService {
	 public List<MovieDTO> getAllMovies(); 
	 public MovieDTO getMovieById(Long movieId)throws NotFoundException;
	 public MovieDTO saveMovie(MovieDTO movieDto);
	 public MovieDTO updateMovie( MovieDTO movieDto)throws NotFoundException;
	 public MovieDTO deleteMovie( Long movieid)throws NotFoundException;
	 public List<ActorDTO> getActorsInMovie(Long movieId)throws NotFoundException;
	 public ActorDTO assignActorToMovie(Long movieId, Long actorId)throws NotFoundException;
}
