package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Space;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Interfaz del servicio de espacios.
 */
public interface SpaceService {
    Space getSpace(Long id);

    List<Space> getAllSpaces();

    boolean isAvailable(Long spaceId, LocalDateTime start, LocalDateTime end);

    Space createSpace(Space space);

    Space updateSpace(Long id, Space space);

    void deleteSpace(Long id);
}