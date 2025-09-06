package com.turing.javaee7.jpa.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.turing.javaee7.jpa.dto.TitleAndGenre;
import com.turing.javaee7.jpa.dto.TitleAndGenreRecord;
import com.turing.javaee7.jpa.dto.TitleGenreClass;
import com.turing.javaee7.jpa.dto.TitleGenreYearRecord;
import com.turing.javaee7.jpa.model.entity.Movie;

import jakarta.transaction.Transactional;

public interface MovieRepository extends JpaRepository<Movie, Long>,JpaSpecificationExecutor<Movie> {
//Query Methods
	public List<Movie> findByYear(Long year);
	public List<Movie> findByYearGreaterThan(Long year);
	public List<Movie> findByYearAndGenre(Long year, String gener);	
	public List<Movie> findByYearOrGenre(Long year, String gener);
	
	public List<Movie> findByGenreOrderByYearDesc(String gener);
	
	public List<Movie> findByTitleContaining(String title);
	public List<Movie> findByTitleIgnoreCase(String title);
	public List<Movie> findByTitleContainingIgnoreCase(String title);
	public List<Movie> findByTitleContainingIgnoreCaseAndYearGreaterThan(String title, Long year);
	public List<Movie> findByTitleLike(String title);

	
	public List<Movie> findDistinctByGenre(String genre);
	
	public Integer countByGenre(String genre);
	public boolean existsMovieByTitle(String title);
	
	public List<Movie> findMoviesByGenreIn(List<String> genres);
	
	
	public List<Movie> findFirst2ByGenre(String genre);
	public Long deleteMovieByGenre(String genre);
	
	// JPA Query

		@Query("SELECT m FROM Movie m WHERE m.year = ?1")
		public List<Movie> findMovieByYear(Long year);

		@Query(value="SELECT * FROM Movie WHERE year = ?1",nativeQuery = true)
		public List<Movie> findMovieByYearNative(Long year);

	// JPQL
		
	@Query("SELECT m FROM Movie m")
	public List<Movie> getAllMovies();

		@Query("SELECT m FROM Movie m WHERE m.genre = ?1")
		public List<Movie> findMoviesByGenre(String genre);

	@Query("SELECT COUNT(m) FROM Movie m WHERE m.genre IN ?1")
	public Long findMoviesCountByGenres(String genre);	
	
	//interface projection
	@Query("SELECT m.title AS title , m.genre AS genre FROM Movie m ")
	public List<TitleAndGenre> findMoviesWithTitleAndGenre(String genre);

	//class projection
	@Query("SELECT m.title AS title , m.genre AS genre FROM Movie m ")
	public List<TitleAndGenreRecord> findMoviesWithTitleAndGenreClassBased(String genre);

	@Query("SELECT m FROM Movie m WHERE m.year > ?1 AND m.genre = ?2")
	public List<TitleGenreYearRecord> findMoviesByYearGreaterThanAndGenre(Long year, String genre);

	@Query("SELECT m.title AS title , m.genre AS genre FROM Movie m ")
	//အောက်ကကောင်က TitleGenreClass  ကို full package နဲ့ပေးမထားလို့ အလုပ်မလုင်ဘူးနော်
	//@Query("SELECT NEW TitleGenreClass(m.title,m.genre) FROM Movie m ")
	public List<TitleGenreClass> findMoviesWithTitleAndGenreClass();

	
	@Query("SELECT  m FROM Movie m JOIN m.actors  a WHERE  a.fullName=?1")
	List<Movie> findAllMovieWithActorIn(String fullName);
	
	@Query("SELECT m FROM Movie m LEFT JOIN m.actors a ON a.id=?1")
	List<Movie> findAllMovieWithActorInLeftJoinWithActorIn(Long id);
	
	@Query("SELECT m From Movie m ORDER BY m.year DESC")
	List<Movie> findAllMovieOrderByYear();
	
	
	@Transactional
	@Modifying
	@Query("UPDATE Movie m SET  m.genre=?2 WHERE m.id=?1")
	int updateGenreByMovieId(Long id , String genre);
	
	@Transactional
	@Modifying
	@Query("DELETE FROM Movie m  WHERE m.id=?1")
	int deleteMovieById(Long id);
	
	
	@Transactional
	@Modifying
//	@Query("Insert Movie(title) VALUES (?1),(?2)")
	@Query("Insert Movie(title) VALUES (:title1),(:title2)")
	int insertTwoMovies(String title1, String title2);
	
}

