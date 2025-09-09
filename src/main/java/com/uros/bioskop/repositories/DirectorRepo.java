package com.uros.bioskop.repositories;

import com.uros.bioskop.entities.DirectorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DirectorRepo extends JpaRepository<DirectorEntity, Long> {

    // Find directors by name
    Optional<DirectorEntity> findByNameContainingIgnoreCase(String name);
}
