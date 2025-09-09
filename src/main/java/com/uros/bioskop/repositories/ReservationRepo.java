package com.uros.bioskop.repositories;

import com.uros.bioskop.entities.ReservationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepo extends JpaRepository<ReservationEntity, Long> {

    List<ReservationEntity> findByUserId(Long userId);
}
