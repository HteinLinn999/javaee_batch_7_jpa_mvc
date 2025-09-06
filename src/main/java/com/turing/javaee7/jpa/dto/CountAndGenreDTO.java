package com.turing.javaee7.jpa.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class CountAndGenreDTO {

	Long count;
	String genre;
	
	public CountAndGenreDTO(Long count, String genre) {
		this.count = count;
		this.genre = genre;
	}
}
