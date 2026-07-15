package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Reservation;

import java.util.HashMap;
import java.util.Map;

/**
 * Decorator concreto - Añade equipamiento adicional a una reserva.
 */
public class EquipmentDecorator extends ReservationDecorator {

    private final Map<String, Double> equipmentRates = new HashMap<>();
    private final Map<String, Integer> selectedEquipment = new HashMap<>();

    public EquipmentDecorator(Reservation decoratedReservation) {
        super(decoratedReservation);
        // Inicializar equipos disponibles con sus tarifas
        equipmentRates.put("Proyector 4K", 15.0);
        equipmentRates.put("Pizarra Digital", 20.0);
        equipmentRates.put("Videoconferencia", 25.0);
        equipmentRates.put("Microfono Inalámbrico", 10.0);
    }

    /**
     * Añade un equipo a la reserva.
     */
    public EquipmentDecorator addEquipment(String equipmentName, int quantity) {
        if (equipmentRates.containsKey(equipmentName)) {
            selectedEquipment.put(equipmentName, quantity);
        } else {
            throw new IllegalArgumentException("Equipo no disponible: " + equipmentName);
        }
        return this;
    }

    /**
     * Añade un equipo con cantidad 1.
     */
    public EquipmentDecorator addEquipment(String equipmentName) {
        return addEquipment(equipmentName, 1);
    }

    @Override
    public Double getTotalCost() {
        double equipmentCost = 0.0;
        for (Map.Entry<String, Integer> entry : selectedEquipment.entrySet()) {
            String equipmentName = entry.getKey();
            int quantity = entry.getValue();
            Double rate = equipmentRates.get(equipmentName);
            if (rate != null) {
                equipmentCost += rate * quantity;
            }
        }
        return decoratedReservation.getTotalCost() + equipmentCost;
    }

    @Override
    public String getDescription() {
        if (selectedEquipment.isEmpty()) {
            return "Sin equipamiento adicional";
        }
        StringBuilder sb = new StringBuilder("Equipamiento: ");
        for (Map.Entry<String, Integer> entry : selectedEquipment.entrySet()) {
            sb.append(entry.getKey())
                    .append(" (x").append(entry.getValue()).append(") S/. ")
                    .append(equipmentRates.get(entry.getKey()) * entry.getValue())
                    .append(", ");
        }
        return sb.substring(0, sb.length() - 2);
    }

    @Override
    public String toString() {
        return decoratedReservation.toString() + " + " + getDescription();
    }

    public Map<String, Integer> getSelectedEquipment() {
        return new HashMap<>(selectedEquipment);
    }

    public Map<String, Double> getEquipmentRates() {
        return new HashMap<>(equipmentRates);
    }
}