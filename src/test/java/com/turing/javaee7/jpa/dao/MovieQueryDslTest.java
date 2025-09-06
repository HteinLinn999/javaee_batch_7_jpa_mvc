package com.turing.javaee7.jpa.dao;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.querydsl.core.Tuple;
import com.turing.javaee7.jpa.dto.CountAndGenreDTO;
import com.turing.javaee7.jpa.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class MovieQueryDslTest {

	@Autowired
	MovieDao movieDao;
	
	//@Test
	public void testFindByYear() {
		log.info("Finding movies by year greater or equal : 2015");
		movieDao.findByYear(2015L).forEach(m -> log.info("Movie: {}", m));
	}
	
//	@Test
	public void testMovieByGenre() {
		log.info("movie by genre ,   only first movie");
		Movie movie = this.movieDao.getFirstMovieByGenre("Drama");
		log.info(" Movie : "+movie);
	}
	
	//@Test
	public void testMovieByYearAndGenre() {
		log.info("movie by genre and Year ");
		List<Movie>  movies= this.movieDao.findByYearAndGenre(null, null);
		movies.forEach(System.err::println);
	}
	
	//@Test
	public void testMovieWhereActorIn() {
		log.info("Inner Join Example with Actor ");
		List<Movie>  movies= this.movieDao.findMovieWithActor("Leonardo DiCaprio");
		movies.forEach(System.err::println);
	}
	
	//@Test
	public void testMoviesOrderByYear() {
		log.info("Order By year ");
		List<Movie>  movies= this.movieDao.findMovieOrderByYear();
		movies.forEach(System.err::println);
	}

//	@Test
	public void testMoviesGroupByGenre() {
		log.info("Group By Genre ");
		List<CountAndGenreDTO>  movies= this.movieDao.findMovieGroupByGenre();
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testMoviesProjections() {
		log.info("Query DSL Projection : ");
		List<Tuple>  movies= this.movieDao.getAllMoviesWithIdName();
		//movies.forEach(System.err::println);
		movies.forEach(t -> log.info("Movie: id= {}, name={}", t.get(0, Long.class), t.get(1, String.class)));
	}
	
	//@Test
		public void testMovieWithGenreSubquery() {
		log.info("Sub Query : ");
		List<Movie>  movies= this.movieDao.findMovieWithGenreSubQuery("Drama");
		
		movies.forEach(System.err::println);
	}
		
		@Test 
		public void testMoviesWithTitleDynamicQuery() {
			log.info("Dynamic Query");
			
			List<String> titles=new ArrayList<>();
			
			titles.add("Titanic 2");
			titles.add("Movie 18");
			
			List<Movie> movies=this.movieDao.findMoviesWithTitleDynamicQuery(titles);
			movies.forEach(System.err::println);
		}
}
