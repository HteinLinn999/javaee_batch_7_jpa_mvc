package com.turing.javaee7.jpa.controller.rest.api.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.turing.javaee7.jpa.common.ApiUtil;
import com.turing.javaee7.jpa.controller.rest.api.MovieApi;
import com.turing.javaee7.jpa.controller.rest.common.ApiSuccessResponse;
import com.turing.javaee7.jpa.controller.rest.common.SuccessCode;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.MovieDTO;
import com.turing.javaee7.jpa.service.MovieService;

import lombok.ToString;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class MovieApiController implements MovieApi {

	@Autowired
	MovieService  movieService;
	
	@Autowired
	ApiUtil apiUtil;
	
	
    @Override
	public ResponseEntity<ApiSuccessResponse<List<MovieDTO>>> getAllMovies() {
		List<MovieDTO> movies= this.movieService.getAllMovies();
		
		return apiUtil.buildSucessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get movie byID ", movies);
	}

	@Override
	public ResponseEntity<ApiSuccessResponse<MovieDTO>> getMovieById(Long movieId) throws NotFoundException {
		log.info("getMovie By Id ");
		MovieDTO movieDto = this.movieService.getMovieById(movieId);
		
		
		return apiUtil.buildSucessResponse(HttpStatus.OK, SuccessCode.SUCCESS.toString(), "Get movie byID ", movieDto);
	}
	

}
