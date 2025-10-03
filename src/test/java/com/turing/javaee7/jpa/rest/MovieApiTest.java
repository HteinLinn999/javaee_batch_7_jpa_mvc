package com.turing.javaee7.jpa.rest;

import static org.hamcrest.CoreMatchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.turing.javaee7.jpa.dto.MovieDTO;
import com.turing.javaee7.jpa.dto.MovieDetailsDTO;
import com.turing.javaee7.jpa.service.MovieService;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
public class MovieApiTest {

	
	@Autowired
	private MockMvc mockMvc;
	
	@MockitoBean
	private MovieService movieService;


	@Test
	void getAllMoviesShouldReturnMovies() throws Exception {
		
		List<MovieDTO> movies=  new ArrayList<>();
		MovieDTO movie1 = new MovieDTO();
		movie1.setId(1L);
		movie1.setTitle("Movie One");
		movie1.setGenre("Action");
		movie1.setYear(2000L);		
		MovieDetailsDTO details1 = new MovieDetailsDTO();
		details1.setDescription("Movie One Details");		
		movie1.setMovieDetails(details1);
		movies.add(movie1);
		
		
		MovieDTO movie2 = new MovieDTO();
		movie2.setId(2L);
		movie2.setTitle("Movie Two");
		movie2.setGenre("Drama");
		movie2.setYear(2001L);		
		MovieDetailsDTO details2 = new MovieDetailsDTO();
		details2.setDescription("Movie Two Details");		
		movie2.setMovieDetails(details2);
		movies.add(movie2);
		
		when(movieService.getAllMovies()).thenReturn(movies);
		
		this.mockMvc.perform(get("/api/movies"))
					.andDo(print())
			.andExpect(status().isOk())
			.andExpect(content().string(containsString("Movie One")));

		
	}	
}
