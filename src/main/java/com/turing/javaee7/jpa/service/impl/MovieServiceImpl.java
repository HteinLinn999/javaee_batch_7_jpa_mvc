package com.turing.javaee7.jpa.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.javaee7.jpa.common.Mapper;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dao.MovieRepository;
import com.turing.javaee7.jpa.dto.MovieDTO;
import com.turing.javaee7.jpa.model.entity.Movie;
import com.turing.javaee7.jpa.service.MovieService;

import jakarta.transaction.Transactional;

@Service
public class MovieServiceImpl implements MovieService {

	@Autowired
    private MovieRepository  movieRepository;
	
	@Autowired
	private Mapper mapper;
		
	
	@Override
	@Transactional
	public List<MovieDTO> getAllMovies() {
		List<Movie> movies=this.movieRepository.findAll();
		
		return mapper.mapList(movies,MovieDTO.class);
	}


	@Override
	@Transactional
	public MovieDTO getMovieById(Long movieId) throws NotFoundException{
		Optional<Movie> movie = this.movieRepository.findById(movieId);
		if(movie.isPresent())
		{
			return mapper.map(movie.get(), MovieDTO.class);
		}
		else
		{
			throw new NotFoundException("Movie ID "+movieId+" Not found");
		}

	}
		
}
