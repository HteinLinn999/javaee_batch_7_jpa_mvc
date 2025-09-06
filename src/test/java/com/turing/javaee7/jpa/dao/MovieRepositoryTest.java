package com.turing.javaee7.jpa.dao;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.turing.javaee7.jpa.model.entity.Movie;
import org.springframework.data.domain.Sort;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MovieRepositoryTest {

	@Autowired
	MovieRepository movieDao;

	//@Test
	public void testPagination() {

		Pageable page = PageRequest.of(0, 5);
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
	}
	@Test
	public void testPaginationWithSort() {
		Pageable page = PageRequest.of(0, 5, Sort.by("year").descending());
		Page<Movie> movies = this.movieDao.findAll(page);
		movies.forEach(System.err::println);
	}

}