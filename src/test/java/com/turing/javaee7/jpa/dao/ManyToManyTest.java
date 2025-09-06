package com.turing.javaee7.jpa.dao;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.turing.javaee7.jpa.model.entity.Actor;
import com.turing.javaee7.jpa.model.entity.Movie;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;


@Slf4j
@Rollback(false)
@SpringBootTest
public class ManyToManyTest {

	@Autowired
	private MovieRepository movieDao;
	
	@Autowired
	private ActorDao actorDao;
	
	
	@Test
	@Transactional
	public void testSetActorsToMovie() {
		
	
		Movie movie =this.movieDao.findById(2L).get();
		
		Actor leonardo= this.actorDao.findById(1L).get();
		Actor kateWinslect= this.actorDao.findById(2L).get();
		
		movie.getActors().add(leonardo);
		movie.getActors().add(kateWinslect);
		
		//အောက်ကလို လုပ်ဖို့တောင်မလိုဘူး
		//leonardo.getMovies().add(movie);
		//kateWinslect.getMovies().add(movie);
		
		//primary table ဖြစ်တဲ့ movie ကိုပဲ save ဖို့လိုတယ်
		this.movieDao.save(movie);
		
	}

//	@Test
	@Transactional
	public void testSetDirectorsToMovie() {
		
	
		Movie movie =this.movieDao.findById(3L).get();
		
		Actor leonardo= this.actorDao.findById(1L).get();
		Actor kateWinslect= this.actorDao.findById(2L).get();
		
		movie.getActors().add(leonardo);
		movie.getActors().add(kateWinslect);
		
		this.movieDao.save(movie);
		
	}

	
	@Test
	@Transactional
	public void testMovieAllSelect() {
		
		List<Movie> movies=this.movieDao.findAll();
		
		for(Movie movie: movies) {
			log.info("movie "+movie.getId()+" have "+movie.getActors().size());
		}
		
	}
}
