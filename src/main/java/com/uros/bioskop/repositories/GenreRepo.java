package com.uros.bioskop.repositories;

import com.uros.bioskop.entities.GenreEntity;
import com.uros.bioskop.entities.MovieEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GenreRepo extends JpaRepository<GenreEntity, Long> {

    Optional<GenreEntity> findByNameContainingIgnoreCase(String name);
}
