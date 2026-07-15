package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.SpaceType;

/**
 * Fábrica concreta para crear salas de reuniones pequeñas (4-6 personas).
 */
public class MeetingRoomSmallFactory implements SpaceFactory {

    @Override
    public Space createSpace(String name, String description, Integer capacity, Double hourlyRate) {
        // Si no se especifica capacidad, usar valor por defecto para salas pequeñas
        if (capacity == null || capacity <= 0) {
            capacity = 4;
        }
        return new Space(name, description, capacity, hourlyRate, SpaceType.MEETING_ROOM_SMALL);
    }

    @Override
    public SpaceType getSpaceType() {
        return SpaceType.MEETING_ROOM_SMALL;
    }
}