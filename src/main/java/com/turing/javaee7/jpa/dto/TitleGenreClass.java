package com.turing.javaee7.jpa.dto;

public class TitleGenreClass {

	String title;
	String genre;
	
	public TitleGenreClass(String title,String genre) {
		System.out.println("constructor");
		this.title=title;
		this.genre=genre;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}
	
}
