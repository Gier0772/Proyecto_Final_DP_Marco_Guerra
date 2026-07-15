package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Observer concreto - Actualiza el dashboard en tiempo real.
 */
public class DashboardNotifier implements ReservationObserver {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public void onReservationUpdate(Reservation reservation, String event) {
        String timestamp = LocalDateTime.now().format(FORMATTER);

        System.out.println("📊 [DASHBOARD] Actualización en tiempo real:");
        System.out.println("   [" + timestamp + "] Reserva #" + reservation.getId());
        System.out.println("   Cliente: " + reservation.getClient().getName());
        System.out.println("   Espacio: " + reservation.getSpace().getName());
        System.out.println("   Evento: " + event);
        System.out.println("   Estado actual: " + reservation.getStatus());
        System.out.println("   -----");
    }
}