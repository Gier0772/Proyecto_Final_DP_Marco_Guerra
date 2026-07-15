package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Observer concreto - Envía notificaciones por correo electrónico.
 */
public class EmailNotifier implements ReservationObserver {

    @Override
    public void onReservationUpdate(Reservation reservation, String event) {
        String email = reservation.getClient().getEmail();
        String clientName = reservation.getClient().getName();
        Long reservationId = reservation.getId();
        String spaceName = reservation.getSpace().getName();

        System.out.println("📧 [EMAIL] Enviando correo a: " + email);
        System.out.println("   Asunto: Actualización de reserva #" + reservationId);
        System.out.println("   Hola " + clientName + ",");
        System.out.println("   Tu reserva en '" + spaceName + "' ha sido " + event + ".");
        System.out.println("   Fecha: " + reservation.getStartTime() + " - " + reservation.getEndTime());
        System.out.println("   Estado actual: " + reservation.getStatus());
        System.out.println("   -----");
    }
}