package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Estado: Reserva cancelada. Estado terminal.
 */
public class CancelledState implements ReservationState {

    @Override
    public void confirm(Reservation reservation) {
        throw new IllegalStateException("No se puede confirmar una reserva cancelada");
    }

    @Override
    public void start(Reservation reservation) {
        throw new IllegalStateException("No se puede iniciar una reserva cancelada");
    }

    @Override
    public void complete(Reservation reservation) {
        throw new IllegalStateException("No se puede completar una reserva cancelada");
    }

    @Override
    public void cancel(Reservation reservation) {
        throw new IllegalStateException("La reserva ya está cancelada");
    }

    @Override
    public String getStateName() {
        return "CANCELLED";
    }
}