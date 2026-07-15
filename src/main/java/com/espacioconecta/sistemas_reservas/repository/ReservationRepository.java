package com.espacioconecta.sistemas_reservas.repository;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}