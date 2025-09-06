package com.turing.javaee7.jpa.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.turing.javaee7.jpa.dao.BookDao;
import com.turing.javaee7.jpa.dto.BookDto;
import com.turing.javaee7.jpa.model.entity.Book;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class MovieServiceTest {

	@Autowired
	BookService bookService;
	
	@MockitoBean
	BookDao bookDao;

	List<Book> books;
	
	@BeforeEach
	public void setUp() {
		
		log.info("BeforeEach  run before each test method");

		books=new ArrayList<>();
		
		Book book1 = new Book();
		book1.setId(1L);
		book1.setTitle("Book One");
		book1.setAuthor("Author One");
		book1.setPrice(29L);
		book1.setDescription("Description of Book One");
		books.add(book1);
		
		
		Book book2 = new Book();
		book2.setId(2L);
		book2.setTitle("Book Two");
		book2.setAuthor("Author Two");
		book2.setPrice(39L);
		book2.setDescription("Description of Book Two");
		books.add(book2);
		
	}
	
	@Test
	public void testGetAllBooks() {
		
		MockitoAnnotations.openMocks(this);
		 Mockito.when(this.bookDao.findAll()).thenReturn(this.books);
//		 List<Book> booksByDao=this.bookDao.findAll();
//		 log.info("Books return by mock :" + booksByDao.size());
		List<BookDto> books = bookService.getAllBooks();
		log.info("Books Size : {}", books.size());
		assertEquals(2,books.size());
	}
}
