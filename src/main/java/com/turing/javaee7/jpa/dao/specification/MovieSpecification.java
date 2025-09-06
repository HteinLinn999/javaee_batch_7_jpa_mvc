package com.turing.javaee7.jpa.dao.specification;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.turing.javaee7.jpa.model.entity.Actor;
import com.turing.javaee7.jpa.model.entity.Movie;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaBuilder.In;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class MovieSpecification {

	public static Specification<Movie> getAllMoviesInYear(long year){
		return (root , query ,cb )->{			
			return cb.equal(root.get("year"), year);
		};
	}

	public static Specification<Movie> getAllMoviesInTitle(String title){
		return (root , query ,cb )->{			
			return cb.equal(root.get("title"), title);			
		};
	}
	
	public static Specification<Movie> getAllMoviesInYearGt(long year){
		return (root , query ,cb )->{			
			return cb.gt(root.get("year"), year);			
		};
	}
	
	public static Specification<Movie> getAllMoviesInYearByPredicate(long year){
		return new Specification<Movie>() {
		private static final long serialVersionUID=1L;
		
		@Override
		public Predicate toPredicate(Root<Movie> root,
				CriteriaQuery<?> query,	
				CriteriaBuilder cb) {
				return cb.equal(root.<Long>get("year"), year);
			}
		};
	}
	
	
	public static Specification<Movie> getMovieByTitleOrYear(String title,Long year){
		return (root , query ,cb )->{			

			List<Predicate> predicates = new ArrayList<>();
			
			if(title!=null) {
				predicates.add(cb.equal(root.get("title"), title));
			}
			if(year!=null) {
				predicates.add(cb.equal(root.get("year"), year));
			}
			
			if(predicates.size()!=0) {
			
				Predicate or= cb.or(predicates.toArray(new Predicate[] {}));
				
				query.where(or);
				return or;
			}
			
			else {
				return query.getRestriction();
			}
		};
	}
	
	
	public  static Specification<Movie> getMovieWhereActorIn(String actor){
		
		return (root, query, cb) -> {
			Join<Movie, Actor> actors = root.join("actors");
			
			return cb.like(actors.get("fullName"), "%"+actor+"%");
		};
	}
	
public  static Specification<Movie> getMovieOrderByYear(){
		
		return (root, query, cb) -> {

			   query.orderBy(cb.asc(root.get("year")));
			   
			   return query.getRestriction();
		
		};
	}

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
