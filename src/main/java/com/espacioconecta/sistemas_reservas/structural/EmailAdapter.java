package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Client;
import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Adaptador para enviar notificaciones por correo electrónico.
 * Implementa NotificationService.
 */
public class EmailAdapter implements NotificationService {

    @Override
    public void sendConfirmation(Client client, Reservation reservation) {
        System.out.println("📧 [Email] Confirmación enviada a: " + client.getEmail());
        System.out.println("   Reserva #" + reservation.getId() + " - " + reservation.getSpace().getName());
        System.out.println("   Fecha: " + reservation.getStartTime() + " a " + reservation.getEndTime());
    }

    @Override
    public void sendCancellation(Client client, Reservation reservation) {
        System.out.println("📧 [Email] Cancelación enviada a: " + client.getEmail());
        System.out.println("   Reserva #" + reservation.getId() + " cancelada");
    }

    @Override
    public void sendReminder(Client client, Reservation reservation) {
        System.out.println("📧 [Email] Recordatorio enviado a: " + client.getEmail());
        System.out.println("   Reserva #" + reservation.getId() + " - " + reservation.getSpace().getName());
        System.out.println("   Inicio: " + reservation.getStartTime());
    }
}