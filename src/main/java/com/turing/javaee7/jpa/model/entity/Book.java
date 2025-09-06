package com.turing.javaee7.jpa.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Book {

	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	//@Column(nullable = false, length = 100)
	@Column
	private String title;
	
	@Column
	private String author;
	
	@Column
	private String description;
	
	@Column
	private Long price;
	
}
