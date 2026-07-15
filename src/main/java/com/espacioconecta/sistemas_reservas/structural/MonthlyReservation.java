package com.espacioconecta.sistemas_reservas.structural;

/**
 * Abstracción concreta - Reserva por meses.
 */
public class MonthlyReservation extends ReservationType {

    private final int months;

    public MonthlyReservation(SpaceImplementation spaceImplementation, int months) {
        super(spaceImplementation);
        this.months = months > 0 ? months : 1;
    }

    @Override
    public double calculatePrice() {
        return spaceImplementation.getMonthlyRate() * months;
    }

    @Override
    public String getDescription() {
        return "Reserva por " + months + " meses en " + spaceImplementation.getSpaceType() +
                " (" + spaceImplementation.getLocation() + ")";
    }

    @Override
    public String getDuration() {
        return months + " mes(es)";
    }

    public int getMonths() {
        return months;
    }
}