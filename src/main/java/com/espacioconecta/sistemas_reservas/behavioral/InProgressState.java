package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;

/**
 * Estado: Reserva en curso (el cliente está usando el espacio).
 */
public class InProgressState implements ReservationState {

    @Override
    public void confirm(Reservation reservation) {
        throw new IllegalStateException("La reserva ya está en progreso, no se puede confirmar");
    }

    @Override
    public void start(Reservation reservation) {
        throw new IllegalStateException("La reserva ya está en progreso");
    }

    @Override
    public void complete(Reservation reservation) {
        if (reservation.getStatus() == ReservationStatus.IN_PROGRESS) {
            reservation.setStatus(ReservationStatus.COMPLETED);
            System.out.println("🏁 Reserva completada: " + reservation.getId());
        } else {
            throw new IllegalStateException("No se puede completar una reserva en estado: " + reservation.getStatus());
        }
    }

    @Override
    public void cancel(Reservation reservation) {
        throw new IllegalStateException("No se puede cancelar una reserva en progreso");
    }

    @Override
    public String getStateName() {
        return "IN_PROGRESS";
    }
}