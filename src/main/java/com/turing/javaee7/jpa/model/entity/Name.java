package com.turing.javaee7.jpa.model.entity;

import org.hibernate.annotations.ColumnTransformer;
import org.hibernate.annotations.Formula;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Name {

	@Column
	// @ColumnTransformer(read="UPPER(first_name)")
	String firstName;

	@Column
	String lastName;

	// @Transient
	@Formula(value = "CONCAT(first_name,\" \",last_name)")
	String fullName;

}
