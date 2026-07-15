package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;
//import com.espacioconecta.sistemas_reservas.model.Client;//
//import com.espacioconecta.sistemas_reservas.model.Space;//
import com.espacioconecta.sistemas_reservas.model.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Memento - Almacena el estado completo de una reserva en un momento dado.
 * Es inmutable y solo permite leer los datos guardados.
 */
public class ReservationMemento {

    // Estado inmutable de la reserva
    private final Long id;
    private final Long clientId;
    private final Long spaceId;
    private final LocalDateTime startTime;
    private final LocalDateTime endTime;
    private final List<Long> serviceIds;
    private final Double totalCost;
    private final ReservationStatus status;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final LocalDateTime savedAt;

    /**
     * Constructor que captura el estado de una reserva.
     */
    public ReservationMemento(Reservation reservation) {
        this.id = reservation.getId();
        this.clientId = reservation.getClient() != null ? reservation.getClient().getId() : null;
        this.spaceId = reservation.getSpace() != null ? reservation.getSpace().getId() : null;
        this.startTime = reservation.getStartTime();
        this.endTime = reservation.getEndTime();
        this.serviceIds = new ArrayList<>();
        if (reservation.getServices() != null) {
            for (Service service : reservation.getServices()) {
                this.serviceIds.add(service.getId());
            }
        }
        this.totalCost = reservation.getTotalCost();
        this.status = reservation.getStatus();
        this.createdAt = reservation.getCreatedAt();
        this.updatedAt = reservation.getUpdatedAt();
        this.savedAt = LocalDateTime.now();
    }

    // ============================================================
    // GETTERS - Solo lectura
    // ============================================================

    public Long getId() {
        return id;
    }

    public Long getClientId() {
        return clientId;
    }

    public Long getSpaceId() {
        return spaceId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public List<Long> getServiceIds() {
        return new ArrayList<>(serviceIds);
    }

    public Double getTotalCost() {
        return totalCost;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getSavedAt() {
        return savedAt;
    }

    @Override
    public String toString() {
        return "ReservationMemento{" +
                "id=" + id +
                ", status=" + status +
                ", savedAt=" + savedAt +
                '}';
    }
}