package com.turing.javaee7.jpa.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.turing.javaee7.jpa.model.entity.Book;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@SpringBootTest
public class BookDaoTest {

	@Autowired
	private BookDao bookDao;

	@Test
	public void testFindAll() {
		
		//Arrange , Act
		List<Book> books=bookDao.findAll(); 
		
		//Assert
		assertTrue(books.size()>0);
		
		for(Book book: books) {
			log.info("book : "+book);
		}
				
	}

	@Test
	public void testCount() {
		log.info("Total books: {}", bookDao.count());
	}

	// @Test
	public void testSaveBook() {
		Book book = new Book();
		// book.setId(2L);
		book.setTitle("Other 3");
		book.setAuthor("McGraw-Hill");
		book.setDescription("Other 3 description");
		book.setPrice(58L);
		bookDao.save(book);

		log.info("Saved book: {}", book);

	}
	
	
	@Test
	public void testGetById() {
		
		Optional<Book> book=this.bookDao.findById(1L);
		
		if (book.isPresent()) {
			log.info("Book found: {}", book.get());
			assertTrue(book.get().getId() == 1L);
			assertEquals("Effective Java", book.get().getTitle());
		} else {
			log.info("Book not found");
		}
	}
	
	@Test
	public void testDeleteById() {

		Long bookId = 3L; // Assuming this book exists
		bookDao.deleteById(bookId);

		Optional<Book> deletedBook = bookDao.findById(bookId);
		assertTrue(deletedBook.isEmpty(), "Book should be deleted");

		log.info("Book with ID {} deleted successfully", bookId);
	}

}
