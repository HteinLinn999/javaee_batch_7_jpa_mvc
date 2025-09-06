package com.turing.javaee7.jpa.dto;

import java.util.List;
import com.turing.javaee7.jpa.model.entity.Movie;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MovieDTO {
    private Long id;
    private String title;
    private Long year;
    private String genre;
    private List<CommentDTO> comments;

    // Required no-arg constructor
    public MovieDTO() {}

    // Existing constructor
    public MovieDTO(Movie movie) {
        this.id = movie.getId();
        this.title = movie.getTitle();
        this.year = movie.getYear();
        this.genre = movie.getGenre();
        this.comments = movie.getComments().stream()
        		.map(comment -> {
        			                    CommentDTO commentDTO = new CommentDTO();
                    commentDTO.setId(comment.getId());
                    commentDTO.setComment(comment.getComment());
                    commentDTO.setMovieId(movie.getId());
                    return commentDTO;
                })
                .toList();
        		}

            
    }


