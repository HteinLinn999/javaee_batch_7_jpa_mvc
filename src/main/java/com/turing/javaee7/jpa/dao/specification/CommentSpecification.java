package com.turing.javaee7.jpa.dao.specification;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.turing.javaee7.jpa.model.entity.Movie;

import jakarta.persistence.criteria.CriteriaBuilder.In;

public class CommentSpecification {

	public static Specification<Movie>  getMovieInGenre(List<String> genres){
		return (root , query , cb)->{
			In<String> inClause = cb.in(root.get("genre"));
			for(String genre : genres) {
	            inClause.value(genre);
	        }
			return inClause;
		};
}
}
