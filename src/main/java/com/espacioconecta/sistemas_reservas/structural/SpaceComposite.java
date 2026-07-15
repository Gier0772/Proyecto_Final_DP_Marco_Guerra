package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.SpaceType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Composite - Representa un grupo de espacios (piso, edificio, zona).
 * Permite tratar un conjunto de espacios como un solo espacio.
 */
public class SpaceComposite extends SpaceComponent {

    private final List<SpaceComponent> components = new ArrayList<>();

    public SpaceComposite(String name, String description) {
        super(name, description);
    }

    @Override
    public void addComponent(SpaceComponent component) {
        if (component != null && !components.contains(component)) {
            components.add(component);
        }
    }

    @Override
    public void removeComponent(SpaceComponent component) {
        components.remove(component);
    }

    @Override
    public List<SpaceComponent> getComponents() {
        return new ArrayList<>(components);
    }

    @Override
    public boolean isAvailable(LocalDateTime start, LocalDateTime end) {
        // Un compuesto está disponible si todos sus componentes están disponibles
        for (SpaceComponent component : components) {
            if (!component.isAvailable(start, end)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int getTotalCapacity() {
        int total = 0;
        for (SpaceComponent component : components) {
            total += component.getTotalCapacity();
        }
        return total;
    }

    @Override
    public double getHourlyRate() {
        // Tarifa promedio ponderada
        if (components.isEmpty()) {
            return 0.0;
        }
        double totalRate = 0.0;
        for (SpaceComponent component : components) {
            totalRate += component.getHourlyRate();
        }
        return totalRate / components.size();
    }

    @Override
    public SpaceType getType() {
        return null; // Los compuestos no tienen un tipo único
    }

    /**
     * Busca un espacio por su nombre dentro del compuesto.
     */
    public SpaceComponent findSpaceByName(String name) {
        for (SpaceComponent component : components) {
            if (component.getName().equalsIgnoreCase(name)) {
                return component;
            }
            // Si es un compuesto, buscar recursivamente
            if (component instanceof SpaceComposite) {
                SpaceComponent found = ((SpaceComposite) component).findSpaceByName(name);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    /**
     * Obtiene todos los espacios individuales dentro del compuesto.
     */
    public List<IndividualSpace> getAllIndividualSpaces() {
        List<IndividualSpace> result = new ArrayList<>();
        for (SpaceComponent component : components) {
            if (component instanceof IndividualSpace) {
                result.add((IndividualSpace) component);
            } else if (component instanceof SpaceComposite) {
                result.addAll(((SpaceComposite) component).getAllIndividualSpaces());
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return name + " (Compuesto: " + components.size() + " componentes, Capacidad total: " + getTotalCapacity()
                + ")";
    }
}