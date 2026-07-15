package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Client;
import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;
import com.espacioconecta.sistemas_reservas.model.Service;
import com.espacioconecta.sistemas_reservas.model.Space;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Decorator - Clase base abstracta para todos los decoradores de reservas.
 * Permite añadir funcionalidades adicionales a una reserva sin modificar su
 * clase base.
 */
public abstract class ReservationDecorator extends Reservation {

    protected Reservation decoratedReservation;

    public ReservationDecorator(Reservation decoratedReservation) {
        this.decoratedReservation = decoratedReservation;
    }

    @Override
    public Long getId() {
        return decoratedReservation.getId();
    }

    @Override
    public Client getClient() {
        return decoratedReservation.getClient();
    }

    @Override
    public Space getSpace() {
        return decoratedReservation.getSpace();
    }

    @Override
    public LocalDateTime getStartTime() {
        return decoratedReservation.getStartTime();
    }

    @Override
    public LocalDateTime getEndTime() {
        return decoratedReservation.getEndTime();
    }

    @Override
    public List<Service> getServices() {
        return decoratedReservation.getServices();
    }

    @Override
    public Double getTotalCost() {
        return decoratedReservation.getTotalCost();
    }

    @Override
    public ReservationStatus getStatus() {
        return decoratedReservation.getStatus();
    }

    @Override
    public String toString() {
        return decoratedReservation.toString();
    }

    /**
     * Método que deben implementar los decoradores para añadir su descripción.
     */
    public abstract String getDescription();
}