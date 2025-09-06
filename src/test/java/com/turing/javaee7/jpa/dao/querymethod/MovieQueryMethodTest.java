package com.turing.javaee7.jpa.dao.querymethod;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.javaee7.jpa.dao.MovieRepository;
import com.turing.javaee7.jpa.model.entity.Movie;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(value = false) // Disable rollback for this test class
public class MovieQueryMethodTest {

	@Autowired
	MovieRepository movieDao;
	
/*	@Test	
	public void  testFindByYear() {
		Long year = 2005L;
		log.info("Finding movies by year: {}", year);

		movieDao.findByYear(year).forEach(movie -> {
			log.info("Found movie: {} (ID: {})", movie.getTitle(), movie.getId());
		});

		assertNotEquals(0, movieDao.findByYear(year).size(), "No movies found for the specified year");
	}
*/ 
	
/*
	@Test	
	public void  testFindByYearAndGenre() {
		List<Movie> movies= this.movieDao.findByYearAndGenre(2009L, "Action");
		
		movies.forEach(System.err::println);
	}
*/

/*	@Test	
	public void  testFindByYearOrGenre() {
		List<Movie> movies= this.movieDao.findByYearOrGenre(2009L, "Action");
		
		movies.forEach(System.err::println);
	}
*/
	
//	@Test	
//	public void  testFindByGenreOrderByYearDesc() {
//		List<Movie> movies= this.movieDao.findByGenreOrderByYearDesc("Action");
//		
//		movies.forEach(System.err::println);
//	}

	//@Test	
	public void  testFindDistincByGenre() {
		List<Movie> movies= this.movieDao.findDistinctByGenre("Drama");
		
		movies.forEach(System.err::println);
	}
	
//	@Test	
	public void  testCountByGenre() {
		Integer movies= this.movieDao.countByGenre("Action");
		
		log.info("Number of Action movies: {}", movies);
		log.info("Number of total movies: {}", this.movieDao.count());
	}

//	@Test
	public void testExistsMovieByTitle() {
		
		String title = "Inception";
		boolean exists = this.movieDao.existsMovieByTitle(title);

		log.info("Does the movie '{}' exist? {}", title, exists);

		assertNotEquals(false, exists, "The movie should exist in the database");
	}
	
//	@Test
	public void testFindByYearGreaterThan() {
		Long year = 2000L;
		log.info("Finding movies with year greater than: {}", year);

		List<Movie> movies = movieDao.findByYearGreaterThan(year);
		movies.forEach(movie -> {
			log.info("Found movie: {} (ID: {})", movie.getTitle(), movie.getId());
		});

		assertNotEquals(0, movies.size(), "No movies found for the specified year greater than");
		log.info("Total movies found: {}", movies.size());
		
	}
	
	
	//@Test
	public void testFindMoviesByGenreIn() {
		List<String> genres = List.of("Action", "Drama");
		log.info("Finding movies by genres: {}", genres);

		List<Movie> movies = movieDao.findMoviesByGenreIn(genres);
		movies.forEach(movie -> {
			log.info("Found movie: {} (ID: {})", movie.getTitle(), movie.getId());
		});

		assertNotEquals(0, movies.size(), "No movies found for the specified genres");
		log.info("Total movies found: {}", movies.size());
	}
	
	
//	@Test
	public void testFindByTitleContainingIgnoreCase() {
		String title = "inception";
		log.info("Finding movies containing title (ignore case): {}", title);

		List<Movie> movies = movieDao.findByTitleContainingIgnoreCase(title);
		movies.forEach(movie -> {
			log.info("Found movie: {} (ID: {})", movie.getTitle(), movie.getId());
		});

		assertNotEquals(0, movies.size(), "No movies found containing the specified title");
		log.info("Total movies found: {}", movies.size());
	}
	
//	@Test
	public void testFindByTitleLike() {
		String title = "movie";
		log.info("Finding movies with title like: {}", title);

		List<Movie> movies = movieDao.findByTitleLike("%" + title + "%");
		movies.forEach(movie -> {
			log.info("Found movie: {} (ID: {})", movie.getTitle(), movie.getId());
		});

		assertNotEquals(0, movies.size(), "No movies found with the specified title pattern");
		log.info("Total movies found: {}", movies.size());
	}

	//@Test
	public void testFindFirst2ByGenre() {
		
		List<Movie> movies= this.movieDao.findFirst2ByGenre("Drama");
		movies.forEach(System.err::println);
	}
	
//	@Test
	@Transactional
	public void testDeleteByGenre() {

		Long deletedCount = this.movieDao.deleteMovieByGenre("Horror");

		log.info("Number of movies deleted with genre 'Horror': {}", deletedCount);

	}

	
	//JPA QUery testing	
//	@Test
	public void  testMoSvieByYearJpaQuery() {
	
		List<Movie> movies=this.movieDao.findMovieByYear(2015L);		
		movies.forEach(System.err::println);
	
	}
	@Test
	public void  testMoSvieByYearNativeQuery() {	
		List<Movie> movies=this.movieDao.findMovieByYearNative(2015L);		
		movies.forEach(System.err::println);	
	}
	
}
