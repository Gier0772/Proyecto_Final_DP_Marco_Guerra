package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;

/**
 * Estado: Reserva creada pero no confirmada.
 */
public class CreatedState implements ReservationState {

    @Override
    public void confirm(Reservation reservation) {
        if (reservation.getStatus() == ReservationStatus.CREATED) {
            reservation.setStatus(ReservationStatus.CONFIRMED);
            System.out.println("✅ Reserva confirmada: " + reservation.getId());
        } else {
            throw new IllegalStateException("No se puede confirmar una reserva en estado: " + reservation.getStatus());
        }
    }

    @Override
    public void start(Reservation reservation) {
        throw new IllegalStateException("No se puede iniciar una reserva no confirmada");
    }

    @Override
    public void complete(Reservation reservation) {
        throw new IllegalStateException("No se puede completar una reserva no confirmada");
    }

    @Override
    public void cancel(Reservation reservation) {
        if (reservation.getStatus() == ReservationStatus.CREATED) {
            reservation.setStatus(ReservationStatus.CANCELLED);
            System.out.println("❌ Reserva cancelada (CREATED): " + reservation.getId());
        } else {
            throw new IllegalStateException("No se puede cancelar una reserva en estado: " + reservation.getStatus());
        }
    }

    @Override
    public String getStateName() {
        return "CREATED";
    }
}