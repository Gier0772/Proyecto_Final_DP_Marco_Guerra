package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.SpaceType;

/**
 * Fábrica concreta para crear salas de reuniones grandes (10-12 personas).
 */
public class MeetingRoomLargeFactory implements SpaceFactory {

    @Override
    public Space createSpace(String name, String description, Integer capacity, Double hourlyRate) {
        if (capacity == null || capacity <= 0) {
            capacity = 10;
        }
        return new Space(name, description, capacity, hourlyRate, SpaceType.MEETING_ROOM_LARGE);
    }

    @Override
    public SpaceType getSpaceType() {
        return SpaceType.MEETING_ROOM_LARGE;
    }
}