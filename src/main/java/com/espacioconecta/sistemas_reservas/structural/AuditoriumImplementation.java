package com.espacioconecta.sistemas_reservas.structural;

/**
 * Implementación concreta - Auditorio.
 */
public class AuditoriumImplementation implements SpaceImplementation {

    private final String location;
    private final int capacity;
    private final String type;

    public AuditoriumImplementation(String location, int capacity, String type) {
        this.location = location;
        this.capacity = capacity;
        this.type = type;
    }

    @Override
    public double getHourlyRate() {
        return 120.0;
    }

    @Override
    public double getDailyRate() {
        return 840.0; // 7 horas * 120
    }

    @Override
    public double getMonthlyRate() {
        return 16800.0; // 20 días * 840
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
        return "Auditorio " + type;
    }
}