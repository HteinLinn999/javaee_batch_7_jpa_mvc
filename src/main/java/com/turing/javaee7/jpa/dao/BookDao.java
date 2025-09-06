package com.turing.javaee7.jpa.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.turing.javaee7.jpa.model.entity.Book;

public interface BookDao extends JpaRepository<Book, Long> {

}
