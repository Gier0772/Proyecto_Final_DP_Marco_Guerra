package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Decorator concreto - Añade servicio de catering a una reserva.
 */
public class CateringDecorator extends ReservationDecorator {

    private static final double CATERING_COST_PER_PERSON = 25.0;
    private final int numberOfPeople;

    public CateringDecorator(Reservation decoratedReservation, int numberOfPeople) {
        super(decoratedReservation);
        this.numberOfPeople = numberOfPeople > 0 ? numberOfPeople : 1;
    }

    @Override
    public Double getTotalCost() {
        double cateringCost = CATERING_COST_PER_PERSON * numberOfPeople;
        return decoratedReservation.getTotalCost() + cateringCost;
    }

    @Override
    public String getDescription() {
        return "Catering para " + numberOfPeople + " personas (S/. " + CATERING_COST_PER_PERSON + " c/u)";
    }

    @Override
    public String toString() {
        return decoratedReservation.toString() + " + " + getDescription();
    }

    public int getNumberOfPeople() {
        return numberOfPeople;
    }
}