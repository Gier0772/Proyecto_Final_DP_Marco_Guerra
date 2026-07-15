package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.SpaceType;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Component - Interfaz base para espacios individuales y compuestos.
 * Define las operaciones comunes para ambos tipos.
 */
public abstract class SpaceComponent {

    protected String name;
    protected String description;

    public SpaceComponent(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /**
     * Obtiene el nombre del espacio o grupo.
     */
    public String getName() {
        return name;
    }

    /**
     * Obtiene la descripción.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Verifica si el espacio está disponible en un rango de tiempo.
     */
    public abstract boolean isAvailable(LocalDateTime start, LocalDateTime end);

    /**
     * Obtiene la capacidad total del espacio o grupo.
     */
    public abstract int getTotalCapacity();

    /**
     * Obtiene la tarifa por hora del espacio o grupo.
     */
    public abstract double getHourlyRate();

    /**
     * Obtiene el tipo de espacio (para espacios individuales) o null (para
     * compuestos).
     */
    public abstract SpaceType getType();

    /**
     * Añade un componente hijo (solo para compuestos).
     */
    public void addComponent(SpaceComponent component) {
        throw new UnsupportedOperationException("Esta operación solo es válida para espacios compuestos");
    }

    /**
     * Elimina un componente hijo (solo para compuestos).
     */
    public void removeComponent(SpaceComponent component) {
        throw new UnsupportedOperationException("Esta operación solo es válida para espacios compuestos");
    }

    /**
     * Obtiene los componentes hijos (solo para compuestos).
     */
    public List<SpaceComponent> getComponents() {
        throw new UnsupportedOperationException("Esta operación solo es válida para espacios compuestos");
    }

    /**
     * Convierte a Space (solo para individuales).
     */
    public Space toSpace() {
        throw new UnsupportedOperationException("Esta operación solo es válida para espacios individuales");
    }

    @Override
    public String toString() {
        return name + " (Capacidad: " + getTotalCapacity() + ", Tarifa: S/. " + getHourlyRate() + "/hora)";
    }
}