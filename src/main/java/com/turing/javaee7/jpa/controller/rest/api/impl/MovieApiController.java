package com.turing.javaee7.jpa.controller.rest.api.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.turing.javaee7.jpa.common.ApiUtil;
import com.turing.javaee7.jpa.controller.rest.api.MovieApi;
import com.turing.javaee7.jpa.controller.rest.common.ApiSuccessResponse;
import com.turing.javaee7.jpa.controller.rest.common.SuccessCode;
import com.turing.javaee7.jpa.controller.rest.exception.BeanValidationException;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.ActorDTO;
import com.turing.javaee7.jpa.dto.MovieDTO;
import com.turing.javaee7.jpa.service.MovieService;

import jakarta.validation.Valid;
import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class MovieApiController implements MovieApi {

	@Autowired
	MovieService movieService;

	@Autowired
	ApiUtil apiUtil;

	
	
	@Override
	public ResponseEntity<ApiSuccessResponse<List<MovieDTO>>> getAllMovies() {
		
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		String currentPrincipalName = authentication.getName();		
		log.info("getAllMovies by User : {} ", currentPrincipalName);
		
		
		UserDetails userDetails = (UserDetails) authentication.getPrincipal();
		System.out.println("User has authorities: " + userDetails.getAuthorities());

		
		List<MovieDTO> movies = this.movieService.getAllMovies();

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get movie byID ", movies);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDTO>> getMovieById(Long movieId) throws NotFoundException {
		log.info("getMovie By Id ");
		MovieDTO movieDto = this.movieService.getMovieById(movieId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get movie byID ", movieDto);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDTO>> createMovie(@Valid @RequestBody MovieDTO movieDTO,
			BindingResult result) throws BeanValidationException {

//		log.info("createMovie  before sending to the Service layer ");
//		log.info("Movie DTO : {} ", movieDTO);

		if (result.hasErrors()) {
			throw new BeanValidationException(result.getAllErrors());
		} else {
			MovieDTO savedMovie = this.movieService.saveMovie(movieDTO);
			return apiUtil.buildSuccessResponse(HttpStatus.CREATED, SuccessCode.SUCCESS.toString(), "Create movie",
					savedMovie);
		}
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDTO>> updateMovie(Long movieId, @Valid @RequestBody MovieDTO movieDto,
			BindingResult bindingResult) throws NotFoundException, BeanValidationException {
		
	    movieDto.setId(movieId);
	    MovieDTO existingMovie = this.movieService.getMovieById(movieId); 

	    log.info("MovieDTO : {}", movieDto);
	    if(bindingResult.hasErrors()){
	        throw new BeanValidationException(bindingResult.getAllErrors());
	    }

	    MovieDTO updatedMovie = this.movieService.updateMovie(movieDto);
	    return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Updated movie ", updatedMovie);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDTO>> deleteMovieById(Long movieId) throws NotFoundException {
		
		MovieDTO deletedMovie = this.movieService.deleteMovie(movieId);
		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Deleted movie ",
				deletedMovie);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<List<ActorDTO>>> getActorsInMovie(Long movieId) throws NotFoundException {

		List<ActorDTO> actors = this.movieService.getActorsInMovie(movieId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get Actors in Movie ",
				actors);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<ActorDTO>> assignActorToMovie(Long movieId, Long actorId)
			throws NotFoundException {
		ActorDTO actorDto = this.movieService.assignActorToMovie(movieId, actorId);

		return apiUtil.buildSuccessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Assigned Actor to Movie ",
				actorDto);

	}
}
