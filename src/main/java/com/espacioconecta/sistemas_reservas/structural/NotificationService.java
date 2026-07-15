package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Client;
import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Interfaz para servicios de notificación.
 */
public interface NotificationService {
    void sendConfirmation(Client client, Reservation reservation);

    void sendCancellation(Client client, Reservation reservation);

    void sendReminder(Client client, Reservation reservation);
}