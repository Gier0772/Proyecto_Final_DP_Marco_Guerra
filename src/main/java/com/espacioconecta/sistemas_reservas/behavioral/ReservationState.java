package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Interfaz que define el comportamiento de una reserva según su estado.
 * State Pattern - Estado base.
 */
public interface ReservationState {

    /**
     * Confirma la reserva.
     */
    void confirm(Reservation reservation);

    /**
     * Inicia el uso del espacio.
     */
    void start(Reservation reservation);

    /**
     * Finaliza el uso del espacio.
     */
    void complete(Reservation reservation);

    /**
     * Cancela la reserva.
     */
    void cancel(Reservation reservation);

    /**
     * Devuelve el nombre del estado.
     */
    String getStateName();
}