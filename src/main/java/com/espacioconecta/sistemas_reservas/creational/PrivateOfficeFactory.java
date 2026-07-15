package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.SpaceType;

/**
 * Fábrica concreta para crear oficinas privadas (1-2 personas).
 */
public class PrivateOfficeFactory implements SpaceFactory {

    @Override
    public Space createSpace(String name, String description, Integer capacity, Double hourlyRate) {
        if (capacity == null || capacity <= 0) {
            capacity = 1;
        }
        return new Space(name, description, capacity, hourlyRate, SpaceType.PRIVATE_OFFICE);
    }

    @Override
    public SpaceType getSpaceType() {
        return SpaceType.PRIVATE_OFFICE;
    }
}