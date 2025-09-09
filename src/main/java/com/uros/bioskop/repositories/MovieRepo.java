package com.uros.bioskop.repositories;

import com.uros.bioskop.entities.MovieEntity;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepo extends JpaRepository<MovieEntity, Long> {

    List<MovieEntity> findByNameContainingIgnoreCase(String name);
    List<MovieEntity> findByGenres_NameIgnoreCase(String genreName);

    List<MovieEntity> findByDirector_NameIgnoreCase(String directorName);

        @Query("SELECT m FROM MovieEntity m " +
                "WHERE (:title IS NULL OR LOWER(m.name) LIKE LOWER(CONCAT('%', :title, '%'))) " +
                "AND (:director IS NULL OR LOWER(m.director.name) LIKE LOWER(CONCAT('%', :director, '%'))) " +
                "AND (:genre IS NULL OR EXISTS (SELECT g FROM m.genres g WHERE LOWER(g.name) LIKE LOWER(CONCAT('%', :genre, '%'))))")
        List<MovieEntity> searchMovies(@Param("title") String title,
                                       @Param("director") String director,
                                       @Param("genre") String genre);

}
