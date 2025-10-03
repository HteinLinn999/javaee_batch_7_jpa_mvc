package com.turing.javaee7.jpa.controller.rest.api;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.turing.javaee7.jpa.controller.rest.common.ApiSuccessResponse;
import com.turing.javaee7.jpa.controller.rest.exception.BeanValidationException;
import com.turing.javaee7.jpa.controller.rest.exception.NotFoundException;
import com.turing.javaee7.jpa.dto.ActorDTO;
import com.turing.javaee7.jpa.dto.MovieDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

@RequestMapping("/api/movies")
public interface MovieApi {

	@GetMapping
	ResponseEntity<ApiSuccessResponse<List<MovieDTO>>> getAllMovies();

	@Operation(summary = "Get a movie by its id")
	@ApiResponses(value = {
			@ApiResponse(responseCode = "200", description = "Found the movie", content = {
					@Content(mediaType = "application/json", schema = @Schema(implementation = MovieDTO.class)) }),
			@ApiResponse(responseCode = "400", description = "Invalid id supplied", content = @Content),
			@ApiResponse(responseCode = "404", description = "Movie not found", content = @Content) })
	@GetMapping(value = "/{movieId}")
	ResponseEntity<ApiSuccessResponse<MovieDTO>> getMovieById(@PathVariable Long movieId) throws NotFoundException;

	@PostMapping
	ResponseEntity<ApiSuccessResponse<MovieDTO>> createMovie(@Valid @RequestBody MovieDTO movieDTO,
			BindingResult result) throws BeanValidationException;

	@PatchMapping(value = "/{movieId}")
	ResponseEntity<ApiSuccessResponse<MovieDTO>> updateMovie(@PathVariable Long movieId,
			@Valid @RequestBody MovieDTO movieDTO, BindingResult result)
			throws NotFoundException, BeanValidationException;

	@DeleteMapping(value = "/{movieId}")
	ResponseEntity<ApiSuccessResponse<MovieDTO>> deleteMovieById(@PathVariable Long movieId) throws NotFoundException;

	@GetMapping(value = "/{movieId}/actors")
	ResponseEntity<ApiSuccessResponse<List<ActorDTO>>> getActorsInMovie(@PathVariable Long movieId)
			throws NotFoundException;

	@PostMapping(value = "/{movieId}/assignment/actors/{actorId}")
	ResponseEntity<ApiSuccessResponse<ActorDTO>> assignActorToMovie(@PathVariable Long movieId,
			@PathVariable Long actorId) throws NotFoundException;
}
