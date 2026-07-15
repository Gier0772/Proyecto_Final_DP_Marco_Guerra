package com.espacioconecta.sistemas_reservas.structural;

/**
 * Abstracción concreta - Reserva por días.
 */
public class DailyReservation extends ReservationType {

    private final int days;

    public DailyReservation(SpaceImplementation spaceImplementation, int days) {
        super(spaceImplementation);
        this.days = days > 0 ? days : 1;
    }

    @Override
    public double calculatePrice() {
        return spaceImplementation.getDailyRate() * days;
    }

    @Override
    public String getDescription() {
        return "Reserva por " + days + " días en " + spaceImplementation.getSpaceType() +
                " (" + spaceImplementation.getLocation() + ")";
    }

    @Override
    public String getDuration() {
        return days + " día(s)";
    }

    public int getDays() {
        return days;
    }
}