package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Space;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio real de espacios - Contiene la lógica de negocio real.
 */
public class RealSpaceService implements SpaceService {

    private final Map<Long, Space> spaces = new HashMap<>();
    private Long nextId = 1L;

    public RealSpaceService() {
        // Inicializar con algunos datos de ejemplo
        initializeSampleData();
    }

    private void initializeSampleData() {
        // Los datos se inicializan en la fachada, pero aquí añadimos algunos
        // para tener datos disponibles incluso sin fachada
    }

    @Override
    public Space getSpace(Long id) {
        Space space = spaces.get(id);
        if (space == null) {
            throw new IllegalArgumentException("Espacio no encontrado: " + id);
        }
        return space;
    }

    @Override
    public List<Space> getAllSpaces() {
        return new ArrayList<>(spaces.values());
    }

    @Override
    public boolean isAvailable(Long spaceId, LocalDateTime start, LocalDateTime end) {
        Space space = spaces.get(spaceId);
        if (space == null) {
            throw new IllegalArgumentException("Espacio no encontrado: " + spaceId);
        }
        // En una implementación real, verificarías las reservas
        // Por simplicidad, asumimos que siempre está disponible
        return true;
    }

    @Override
    public Space createSpace(Space space) {
        Long id = nextId++;
        // Usar reflection o setter para asignar ID (en implementación real se usaría
        // JPA)
        // Por simplicidad, creamos un nuevo espacio con ID
        Space newSpace = new Space(
                space.getName(),
                space.getDescription(),
                space.getCapacity(),
                space.getHourlyRate(),
                space.getType());
        // Simular asignación de ID
        spaces.put(id, newSpace);
        return newSpace;
    }

    @Override
    public Space updateSpace(Long id, Space space) {
        if (!spaces.containsKey(id)) {
            throw new IllegalArgumentException("Espacio no encontrado: " + id);
        }
        // En una implementación real, actualizarías los campos
        // Por simplicidad, guardamos el nuevo espacio
        Space updatedSpace = new Space(
                space.getName(),
                space.getDescription(),
                space.getCapacity(),
                space.getHourlyRate(),
                space.getType());
        spaces.put(id, updatedSpace);
        return updatedSpace;
    }

    @Override
    public void deleteSpace(Long id) {
        if (!spaces.containsKey(id)) {
            throw new IllegalArgumentException("Espacio no encontrado: " + id);
        }
        spaces.remove(id);
        System.out.println("🗑️ Espacio eliminado: " + id);
    }
}