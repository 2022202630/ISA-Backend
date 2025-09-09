package com.uros.bioskop.repositories;

import com.uros.bioskop.entities.ActorEntity;
import com.uros.bioskop.entities.GenreEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ActorRepo extends JpaRepository<ActorEntity, Long> {

    Optional<ActorEntity> findByNameContainingIgnoreCase(String name);
}
