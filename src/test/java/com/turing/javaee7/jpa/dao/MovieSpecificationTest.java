package com.turing.javaee7.jpa.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.annotation.Rollback;

import com.turing.javaee7.jpa.dao.specification.MovieSpecification;
import com.turing.javaee7.jpa.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieSpecificationTest {

	@Autowired
	MovieRepository movieDao;
	
//	@Test
	public void testMovieInYear() {
		
		List<Movie> movies=this.movieDao.findAll(MovieSpecification.getAllMoviesInYear(2015));	
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieTitleOrYear() {
		
		Specification<Movie> spec=MovieSpecification.getMovieByTitleOrYear(null, null);	
		
		List<Movie> movies=this.movieDao.findAll(spec);
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieYearGt() {
		
		Specification<Movie> spec=MovieSpecification.getAllMoviesInYearGt(2012L);	
		
		List<Movie> movies=this.movieDao.findAll(spec);
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMovieTitleOrYearGt() {
		
		Specification<Movie> specTitle=MovieSpecification.getAllMoviesInTitle("Titanic 2");
		Specification<Movie> spec=MovieSpecification.getAllMoviesInYearGt(2012L).or(specTitle);	
		
		List<Movie> movies=this.movieDao.findAll(spec);
		movies.forEach(System.err::println);
	}
	
//    @Test
    public void testMovieWhereActorIn() {
    	
    	Specification<Movie > spec = MovieSpecification.getMovieWhereActorIn("Leonardo DiCaprio");
    	List<Movie> movies= this.movieDao.findAll(spec);
    	
    	movies.forEach(System.err::println);    	
    }
    
//    @Test
    public void testMovieOrderBy() {
    	
    	Specification<Movie > spec = MovieSpecification.getMovieOrderByYear();
    	List<Movie> movies= this.movieDao.findAll(spec);
    	
    	movies.forEach(System.err::println);    	
    }
	
    @Test
    public void testMovieWhereGenreIn() {
    	
    	List<String> genres = List.of("Action", "Drama");
    	Specification<Movie > spec = MovieSpecification.getMovieInGenre(genres);
    	List<Movie> movies= this.movieDao.findAll(spec);
    	
    	movies.forEach(System.err::println);    	
    }
}
