package com.uros.bioskop.services;

import com.uros.bioskop.entities.ReservationEntity;
import com.uros.bioskop.repositories.ReservationRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {

    private final ReservationRepo reservationRepo;

    public ReservationService(ReservationRepo reservationRepo) {
        this.reservationRepo = reservationRepo;
    }

    public ReservationEntity saveReservation(ReservationEntity reservation) {
        return reservationRepo.save(reservation);
    }

    public Optional<ReservationEntity> getReservationById(Long id) {
        return reservationRepo.findById(id);
    }
    public List<ReservationEntity> getAllReservations() {
        return reservationRepo.findAll();
    }
}
