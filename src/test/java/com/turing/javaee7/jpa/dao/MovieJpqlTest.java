package com.turing.javaee7.jpa.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.javaee7.jpa.dto.MovieIdAndCommentCountRecord;
import com.turing.javaee7.jpa.dto.TitleAndGenre;
import com.turing.javaee7.jpa.dto.TitleAndGenreRecord;
import com.turing.javaee7.jpa.dto.TitleGenreClass;
import com.turing.javaee7.jpa.dto.TitleGenreYearRecord;
import com.turing.javaee7.jpa.model.entity.Movie;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(value = false) // Disable rollback for this test class)
public class MovieJpqlTest {

	@Autowired
	MovieRepository movieDao;

	@Autowired
	CommentDao commentDao;
	
	
	//@Test
	public void testGetAllMovies() {
		log.info("Retrieving all movies using JPQL...");
		movieDao.getAllMovies().forEach(movie -> log.info(movie.toString()));
	}
	
//	@Test
	public void testFindMoviesByGenre() {
		log.info("Retrieving movies by genre using JPQL...");
		movieDao.findMoviesByGenre("Action").forEach(movie -> log.info(movie.toString()));
	}
	
//	@Test
	public void testFindMoviesByGenreWithCount() {
		long count= this.movieDao.findMoviesCountByGenres("Drama");
		log.info("Count of movies in Action genre: {}", count);
	}
	
	//interface-based projection
//	@Test
	public void testFindMovieWithTitleAndGenre() {
		List<TitleAndGenre> movies=movieDao.findMoviesWithTitleAndGenre("Drama");
		for(TitleAndGenre 	data: movies) {
			log.info("Title :"+data.getTitle()+" , " +" Genre :"+data.getGenre());
		}
	}
	
	//class-based projection
//	@Test
	public void testFindMovieWithTitleAndGenreClassBased() {
		List<TitleAndGenreRecord> movies=movieDao.findMoviesWithTitleAndGenreClassBased("Drama");
		for(TitleAndGenreRecord 	data: movies) {
			log.info("Title :"+data.title()+" , " +" Genre :"+data.genre());
		}
	}
	
//	@Test
	public void testFindMoviesWithYearGreaterThanAndGenre() {
		List<TitleGenreYearRecord> movies = movieDao.findMoviesByYearGreaterThanAndGenre( 2010L,"Action");
		for(TitleGenreYearRecord 	movie: movies) {
			log.info("Title :"+movie.title()+" , " +" Genre :"+movie.genre() +" Year :"+movie.year());
		}
	}
	
	//အောက်ကကောင်က TitleGenreClass  ကို full package နဲ့ပေးမထားလို့ အလုပ်မလုင်ဘူးနော်
	//@Test
	public void testFindMovieWithTitleAndGenreClass() {
		List<TitleGenreClass> movies=movieDao.findMoviesWithTitleAndGenreClass();
		for(TitleGenreClass 	data: movies) {
			log.info("Title :"+data.getTitle()+" , " +" Genre :"+data.getGenre());
		}
	}
	
	
//	@Test
	public void testFindAllMoviesWithActorIn() {
		List<Movie> movies=this.movieDao.findAllMovieWithActorIn("Leonardo DiCaprio");
		movies.forEach(System.err::println);
	}
//	@Test
	public void testfindAllMoviesWithLeftJoin() {
		List<Movie> movies=movieDao.findAllMovieWithActorInLeftJoinWithActorIn(1L);
		movies.forEach(System.err::println);
	}

//	@Test
	public void testFindAllMovesOrderByYear() {
		List<Movie> movies=movieDao.findAllMovieOrderByYear();
		movies.forEach(System.err::println);
	}
	
//	@Test
	public void testJPqlGroupBy() {
		List<MovieIdAndCommentCountRecord> items=commentDao.getNoOfCommentsByMovieId();
		
		for(MovieIdAndCommentCountRecord item:items) {
			log.info("Movie id "+ item.movieId()+" Comment "+item.commentCount());			
		}
	}
	
//	@Test
	public void testJPqlGroupByHaving() {
		List<MovieIdAndCommentCountRecord> items=commentDao.getMovieWhichCommentIsGreaterThan(2);
		
		for(MovieIdAndCommentCountRecord item:items) {
			log.info("Movie id "+ item.movieId()+" Comment "+item.commentCount());			
		}
	}

	
	//@Test
	public void testUpdateQuery() {
		int count= this.movieDao.updateGenreByMovieId(11L, "Sci-Fi");
	
		System.out.print("Updated :"+count);
	}
	
	//@Test
	public void testDeleteQuery() {
		int count= this.movieDao.deleteMovieById(30L);
	
		System.out.print("Movie Deleted  :"+count);
	}
	
	@Test
	public void testInsertQuery() {
		int count= this.movieDao.insertTwoMovies("Title 3", "Title 4");
		log.info("Insert movies :"+count);
	}
	
	
}
