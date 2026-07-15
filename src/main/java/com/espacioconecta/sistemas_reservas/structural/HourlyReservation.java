package com.espacioconecta.sistemas_reservas.structural;

/**
 * Abstracción concreta - Reserva por horas.
 */
public class HourlyReservation extends ReservationType {

    private final int hours;

    public HourlyReservation(SpaceImplementation spaceImplementation, int hours) {
        super(spaceImplementation);
        this.hours = hours > 0 ? hours : 1;
    }

    @Override
    public double calculatePrice() {
        return spaceImplementation.getHourlyRate() * hours;
    }

    @Override
    public String getDescription() {
        return "Reserva por " + hours + " horas en " + spaceImplementation.getSpaceType() +
                " (" + spaceImplementation.getLocation() + ")";
    }

    @Override
    public String getDuration() {
        return hours + " hora(s)";
    }

    public int getHours() {
        return hours;
    }
}