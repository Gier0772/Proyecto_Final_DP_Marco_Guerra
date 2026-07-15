package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Observer concreto - Envía notificaciones por SMS.
 */
public class SMSNotifier implements ReservationObserver {

    @Override
    public void onReservationUpdate(Reservation reservation, String event) {
        String phone = reservation.getClient().getPhone();
        String clientName = reservation.getClient().getName();
        Long reservationId = reservation.getId();

        System.out.println("📱 [SMS] Enviando SMS a: " + phone);
        System.out.println("   " + clientName + ", tu reserva #" + reservationId + " ha sido " + event + ".");
        System.out.println("   Estado: " + reservation.getStatus());
        System.out.println("   -----");
    }
}