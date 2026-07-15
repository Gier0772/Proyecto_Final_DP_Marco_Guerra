package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.SpaceType;

/**
 * Fábrica concreta para crear auditorios (30-40 personas).
 */
public class AuditoriumFactory implements SpaceFactory {

    @Override
    public Space createSpace(String name, String description, Integer capacity, Double hourlyRate) {
        if (capacity == null || capacity <= 0) {
            capacity = 30;
        }
        return new Space(name, description, capacity, hourlyRate, SpaceType.AUDITORIUM);
    }

    @Override
    public SpaceType getSpaceType() {
        return SpaceType.AUDITORIUM;
    }
}