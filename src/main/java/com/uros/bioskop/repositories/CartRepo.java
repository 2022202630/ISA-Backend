package com.uros.bioskop.repositories;

import com.uros.bioskop.entities.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartRepo extends JpaRepository<CartEntity, Long> {

    List<CartEntity> findByUserIdAndCheckedOutFalse(Long userId);

    List<CartEntity> findByUserIdAndCheckedOutTrue(Long userId);
}
