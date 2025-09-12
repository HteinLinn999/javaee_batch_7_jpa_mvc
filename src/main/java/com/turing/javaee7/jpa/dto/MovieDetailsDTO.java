package com.turing.javaee7.jpa.dto;

import com.turing.javaee7.jpa.model.entity.MovieDetails;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class MovieDetailsDTO {
	
	String description;
	
	public MovieDetailsDTO() {}
	public MovieDetailsDTO(MovieDetails movieDetails) {
		this.description = movieDetails.getDescription();
	}
}
