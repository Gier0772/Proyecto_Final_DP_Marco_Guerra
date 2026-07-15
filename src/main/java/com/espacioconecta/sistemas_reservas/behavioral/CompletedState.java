package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Estado: Reserva finalizada. Estado terminal.
 */
public class CompletedState implements ReservationState {

    @Override
    public void confirm(Reservation reservation) {
        throw new IllegalStateException("La reserva ya está completada, no se puede modificar");
    }

    @Override
    public void start(Reservation reservation) {
        throw new IllegalStateException("La reserva ya está completada, no se puede modificar");
    }

    @Override
    public void complete(Reservation reservation) {
        throw new IllegalStateException("La reserva ya está completada");
    }

    @Override
    public void cancel(Reservation reservation) {
        throw new IllegalStateException("No se puede cancelar una reserva completada");
    }

    @Override
    public String getStateName() {
        return "COMPLETED";
    }
}