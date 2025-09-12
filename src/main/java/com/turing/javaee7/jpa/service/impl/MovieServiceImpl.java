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

 
	@Override
	public MovieDTO saveMovie(MovieDTO movieDto) {
		
		Movie movie=  this.mapper.map(movieDto,Movie.class);
		movie = this.movieRepository.save(movie);
		
		MovieDTO result =this.mapper.map(movie, MovieDTO.class);
		return result;
	}


	@Override
	public MovieDTO updateMovie( MovieDTO movieDto) throws NotFoundException {
		
		Optional<Movie> movieResult = this.movieRepository.findById(movieDto.getId());
		
		if(movieResult.isPresent())
		{
			Movie movie = movieResult.get();
			movie.setTitle(movieDto.getTitle());
			movie.setGenre(movieDto.getGenre());
			movie.setYear(movieDto.getYear());
			
			this.movieRepository.save(movie);
			
			return mapper.map(movie, MovieDTO.class);
		}
		else
		{
			throw new NotFoundException("Movie ID "+movieDto.getId()+" Not found");
		}
	}
		
}
