package com.turing.javaee7.jpa.model.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Movie extends BaseEntity {

	@Column
	private String title;

	@Column
	private Long year;

	@Column
	private String genre;

	@OneToOne(optional = false, 
			//mappedBy = "movie", 
			cascade = CascadeType.ALL, 
			fetch = FetchType.LAZY)
	@JoinColumn(name = "movie_details_id") // New foreign key in Movie table
	private MovieDetails movieDetails;
	
	@OneToMany(cascade = CascadeType.ALL,
				fetch = FetchType.LAZY,
				orphanRemoval=true,
				mappedBy = "movie")
	List<Comment> comments =new ArrayList<>();


	@ManyToMany(fetch=FetchType.LAZY,
			cascade= {
					CascadeType.MERGE,
					CascadeType.PERSIST
			})
	@JoinTable(name="actor_in_movie",
				joinColumns= { @JoinColumn(name="movie_id")},
				inverseJoinColumns = {
						@JoinColumn(name="actor_id")
				}						
				)
	private Set<Actor> actors=new HashSet<>();
	
	
	@ManyToMany(fetch=FetchType.LAZY,
			cascade= {
					CascadeType.MERGE,
					CascadeType.PERSIST
			})
	@JoinTable(name="director_in_movie",
				joinColumns= { @JoinColumn(name="movie_id")},
				inverseJoinColumns = {
						@JoinColumn(name="director_id")
				}						
				)
	private Set<Director> directors=new HashSet<>();
		
	@Override
	public String toString() {
		return "Movie [title=" + title + ", year=" + year + ", genre=" + genre + "]";
	}

	
}
