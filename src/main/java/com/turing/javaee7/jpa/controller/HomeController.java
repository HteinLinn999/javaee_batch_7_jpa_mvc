	package com.turing.javaee7.jpa.controller;
	
	import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
	import org.springframework.web.bind.annotation.RestController;

import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.MovieDTO;
	
	import com.turing.javaee7.jpa.service.MovieService;
	
	import jakarta.transaction.Transactional;
	
	@RestController
	@RequestMapping("/api/temp")
	public class HomeController {
	
		@Autowired
		private MovieService movieService;
		
		@GetMapping
		@Transactional
		public List<MovieDTO> getAllMovies() {
			
			return this.movieService.getAllMovies();
		}
		
		
		@GetMapping("/{movieId}")
		Optional<MovieDTO> getMovieById(@PathVariable Long movieId) throws NotFoundException {
			MovieDTO movie = this.movieService.getMovieById(movieId);
			if (movie != null) {
				return Optional.of(movie);
			}
			return Optional.empty();
		}
		
	}
