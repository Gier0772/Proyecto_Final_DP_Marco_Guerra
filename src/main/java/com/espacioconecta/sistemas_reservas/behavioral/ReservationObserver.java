package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Observer - Interfaz que deben implementar los observadores de reservas.
 * Cada observador reacciona ante cambios en el estado de una reserva.
 */
public interface ReservationObserver {

    /**
     * Método llamado cuando una reserva cambia de estado.
     * 
     * @param reservation La reserva que cambió
     * @param event       Descripción del evento ocurrido
     */
    void onReservationUpdate(Reservation reservation, String event);
}