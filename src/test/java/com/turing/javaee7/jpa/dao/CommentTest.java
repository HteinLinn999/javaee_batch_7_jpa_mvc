package com.turing.javaee7.jpa.dao;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.javaee7.jpa.model.entity.Comment;
import com.turing.javaee7.jpa.model.entity.Movie;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
@Rollback(false)
public class CommentTest {

	@Autowired
	MovieRepository movieDao;

	@Test
	@Transactional
	public void testFetchMovie() {

		List<Movie> movies = this.movieDao.findAll();

		for (Movie movie : movies) {
			log.info("Movie :" + movie);
			log.info("Comments :" + movie.getComments().size());
		}
	}

//	@Test
	@Transactional
	public void testSelect() {

		Optional<Movie> selectedMovie = this.movieDao.findById(1L);
		Movie movie = selectedMovie.get();

		log.info("Movie  :" + movie);

		System.err.println("Comments  :" + movie.getComments());
	}

//	@Test
	@Transactional
	public void testInsertComment() {
		Optional<Movie> selectedMovie = this.movieDao.findById(2L);
		Movie movie = selectedMovie.get();

		Comment comment1 = new Comment();
		comment1.setComment("comment 1 for movie 2");

		movie.getComments().add(comment1);
		comment1.setMovie(movie);

		Comment comment2 = new Comment();
		comment2.setComment("comment 2 for movie 2");
		comment2.setMovie(movie);

		movie.getComments().add(comment2);

		this.movieDao.save(movie);

	}

//	@Test
	@Transactional
	public void testInsertMovieWithComment() {

		Movie movie = new Movie();
		movie.setTitle("Movie 6");

		Comment comment1 = new Comment();
		comment1.setComment("comment 1 for movie 6");

		movie.getComments().add(comment1);
		comment1.setMovie(movie);

		Comment comment2 = new Comment();
		comment2.setComment("comment 2 for movie 6");
		comment2.setMovie(movie);

		movie.getComments().add(comment2);

		this.movieDao.save(movie);

	}

	// @Test
	@Transactional
	public void testUpdateComment() {

		Optional<Movie> selectedMovie = this.movieDao.findById(5L);
		Movie movie = selectedMovie.get();

		List<Comment> comments = movie.getComments();

		if (comments != null && !comments.isEmpty()) {
			Comment comment = comments.get(0);
			comment.setComment("Updated comment 1 for movie 4");
			this.movieDao.save(movie);
			log.info("Updated Comment: " + comment);
		} else {
			log.warn("No comments found for movie 4");
		}
	}

	//@Test
	@Transactional
	public void testDeleteComment() {

		Optional<Movie> selectedMovie = this.movieDao.findById(6L);
		Movie movie = selectedMovie.get();

		List<Comment> comments = movie.getComments();

		Comment commentToDelete = comments.get(0);
		comments.remove(0);
		commentToDelete.setMovie(null);
		log.info("Deleted Comment: " + commentToDelete);
		movie.setComments(comments);
		log.info("Comments size :" + comments.size());
		this.movieDao.save(movie);

	}

	//@Test
	@Transactional
	public void testDeleteMovie() {

		Optional<Movie> selectedMovie = this.movieDao.findById(5L);
		Movie movie = selectedMovie.get();

		log.info("Deleting Movie: " + movie);

		this.movieDao.delete(movie);

		log.info("Movie deleted successfully.");
	}
}