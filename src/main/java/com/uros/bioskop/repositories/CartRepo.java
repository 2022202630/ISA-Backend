package com.uros.bioskop.repositories;

import com.uros.bioskop.entities.CartEntity;
import com.uros.bioskop.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepo extends JpaRepository<CartEntity, Long> {
    List<CartEntity> findByUser(UserEntity user);
}
