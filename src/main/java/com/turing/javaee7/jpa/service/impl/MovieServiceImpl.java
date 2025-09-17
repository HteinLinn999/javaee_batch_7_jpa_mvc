package com.turing.javaee7.jpa.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turing.javaee7.jpa.common.Mapper;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dao.MovieRepository;
import com.turing.javaee7.jpa.dto.CommentDTO;
import com.turing.javaee7.jpa.dto.MovieDTO;
import com.turing.javaee7.jpa.model.entity.Comment;
import com.turing.javaee7.jpa.model.entity.Movie;
import com.turing.javaee7.jpa.model.entity.MovieDetails;
import com.turing.javaee7.jpa.service.MovieService;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class MovieServiceImpl implements MovieService {

	@Autowired
	private MovieRepository movieRepository;

	@Autowired
	private Mapper mapper;

	@Override
	@Transactional
	public List<MovieDTO> getAllMovies() {
		List<Movie> movies = this.movieRepository.findAll();

		return mapper.mapList(movies, MovieDTO.class);
	}

	@Override
	@Transactional
	public MovieDTO getMovieById(Long movieId) throws NotFoundException {

		/*
		 * Optional<Movie> movie = this.movieRepository.findById(movieId);
		 * if(movie.isPresent()) { return mapper.map(movie.get(), MovieDTO.class); }
		 * else { throw new NotFoundException("Movie ID "+movieId+" Not found"); }
		 */
		Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new NotFoundException("Movie not found"));

		return mapper.map(movie, MovieDTO.class);
	}

	@Override
	@Transactional
	public MovieDTO saveMovie(MovieDTO movieDto) {

		Movie movie = this.mapper.map(movieDto, Movie.class);
		
		MovieDetails movieDetails = movie.getMovieDetails();
		movieDetails.setMovie(movie);
		
		if (movie.getComments() != null) {
		    for (Comment c : movie.getComments()) {
		        c.setMovie(movie);
		    }
		}

		movie = this.movieRepository.save(movie);

		MovieDTO result = this.mapper.map(movie, MovieDTO.class);
		return result;
	}


	@Override
	@Transactional
	public MovieDTO updateMovie(MovieDTO movieDto) throws NotFoundException {
		Optional<Movie> movieResult = this.movieRepository.findById(movieDto.getId());
		if (movieResult.isPresent()) {
			Movie movie = movieResult.get();
			movie.setGenre(movieDto.getGenre());
			movie.setTitle(movieDto.getTitle());
			movie.setYear(movieDto.getYear());

			MovieDetails movieDetails = movie.getMovieDetails();
			if (movieDetails == null) {
			    movieDetails = new MovieDetails();
			    movie.setMovieDetails(movieDetails);
			}
			movieDetails.setDescription(movieDto.getMovieDetails().getDescription());
			movieDetails.setMovie(movie);
			
			
		    movie.getComments().clear();   // orphanRemoval=true ဆိုတော့ DB ကလည်း auto delete
		    if (movieDto.getComments() != null) {
		    	for (CommentDTO commentDto : movieDto.getComments()) {
		            Comment comment = new Comment();
		            comment.setComment(commentDto.getComment());
		            comment.setMovie(movie);  
		            movie.getComments().add(comment);
		        }
		    }
			
			movie=this.movieRepository.save(movie);
			
			return mapper.map(movie, MovieDTO.class);
		} else {
			throw new NotFoundException("Movie ID " + movieDto.getId() + " Not found");
		}

	}

	@Override
	@Transactional
	public MovieDTO deleteMovie(Long movieId) throws NotFoundException {
		// Optional<Movie> movieResult = this.movieRepository.findById(movieId);

//		log.info("Delete Movie ID : {}", movieId);
//		log.info("Movie Found : {}", movieResult.isPresent());
//		log.info("Movie Details : {}", movieResult);

//		if(movieResult.isPresent()) {
//			Movie movie=movieResult.get();
//			this.movieRepository.deleteById(movieId);
//			return this.mapper.map( movie, MovieDTO.class);
//		}
//		else {
//			throw new NotFoundException("Movie ID "+movieId+" Not found");	
//		}

		Movie movie = movieRepository.findById(movieId).orElseThrow(() -> new NotFoundException("Movie not found"));

		// delete လုပ်ခင် Transaction အတွင်းမှာ mapping လုပ် (lazy fields load လို့ရမယ်)
		MovieDTO dto = mapper.map(movie, MovieDTO.class);

		movieRepository.delete(movie);

		return dto;
	}
}
