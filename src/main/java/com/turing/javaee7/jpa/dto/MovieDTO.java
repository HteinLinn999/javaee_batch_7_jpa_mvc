package com.turing.javaee7.jpa.dto;

import java.util.List;
import com.turing.javaee7.jpa.model.entity.Movie;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class MovieDTO {
    private Long id;

    @NotBlank(message = "{required.movie.title}")
    @Size(min = 3, max = 100, message = "{size.movie.title}")
    private String title;
    
    
    @NotNull(message = "{required.movie.year}")
    private Long year;
    
    @NotBlank(message = "{required.movie.genre}")
    @Size(min = 3, max = 100, message = "{size.movie.genre}")
    private String genre;
    
    
    private List<CommentDTO> comments;

    //ဒါသတ်မှတ်တာနဲ့  movieDetails လဲ မပါမနေရဖြစ်သွားတယ်နော်
    @NotNull(message = "{required.movie.movieDetails}")
    private MovieDetailsDTO movieDetails;

    
    public MovieDTO() {}//ဒါပါမှ အလုပ်လုပ်တာနော်, မပါရင် Jackson က error ပေးတယ်နော်
    // MovieDTO ကို Movie Entity  ပြောင်းဖို့  ZERO constructor တစ်ခု လိုတယ်နော်
    //COMMENT မြင်တိုင်း AI  တွေက ခိုးကျတယ် ထင်မနေနဲ့ စောက်ရူးများ 

    

    public MovieDTO(Movie movie) {
        this.id = movie.getId();
        this.title = movie.getTitle();
        this.year = movie.getYear();
        this.genre = movie.getGenre();
        this.movieDetails = movie.getMovieDetails() != null 
        		? new MovieDetailsDTO(movie.getMovieDetails()) : null;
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


