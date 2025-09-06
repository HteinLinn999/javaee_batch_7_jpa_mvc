package com.turing.javaee7.jpa.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
public class MovieDetails extends BaseEntity {
	
	@Column
	private String  description;

	/*
	@JsonIgnore
	@ToString.Exclude
	@OneToOne(fetch=FetchType.LAZY,
			cascade = CascadeType.ALL)
	@JoinColumn(name="movie_id")
	private Movie movie;
	 */

	@Override
	public String toString() {
		return "MovieDetails [description=" + description + "]";
	}
	
}
