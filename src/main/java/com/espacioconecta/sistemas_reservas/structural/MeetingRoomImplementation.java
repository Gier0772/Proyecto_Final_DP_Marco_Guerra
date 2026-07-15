package com.espacioconecta.sistemas_reservas.structural;

/**
 * Implementación concreta - Sala de reuniones.
 */
public class MeetingRoomImplementation implements SpaceImplementation {

    private final String location;
    private final int capacity;
    private final String type;

    public MeetingRoomImplementation(String location, int capacity, String type) {
        this.location = location;
        this.capacity = capacity;
        this.type = type;
    }

    @Override
    public double getHourlyRate() {
        return 50.0;
    }

    @Override
    public double getDailyRate() {
        return 350.0; // 7 horas * 50
    }

    @Override
    public double getMonthlyRate() {
        return 7000.0; // 20 días * 350
    }

    @Override
    public int getCapacity() {
        return capacity;
    }

    @Override
    public String getLocation() {
        return location;
    }

    @Override
    public String getSpaceType() {
        return "Sala de Reuniones " + type;
    }
}