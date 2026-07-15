package com.espacioconecta.sistemas_reservas.structural;

/**
 * Implementación concreta - Oficina privada.
 */
public class OfficeImplementation implements SpaceImplementation {

    private final String location;
    private final int capacity;
    private final String type;

    public OfficeImplementation(String location, int capacity, String type) {
        this.location = location;
        this.capacity = capacity;
        this.type = type;
    }

    @Override
    public double getHourlyRate() {
        return 35.0;
    }

    @Override
    public double getDailyRate() {
        return 245.0; // 7 horas * 35
    }

    @Override
    public double getMonthlyRate() {
        return 4900.0; // 20 días * 245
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
        return "Oficina Privada " + type;
    }
}