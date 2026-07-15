package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.SpaceType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Leaf - Representa un espacio individual (sala, oficina, auditorio).
 */
public class IndividualSpace extends SpaceComponent {

    private final Space space;
    private final List<ReservationInfo> reservations = new ArrayList<>();

    public IndividualSpace(Space space) {
        super(space.getName(), space.getDescription());
        this.space = space;
    }

    @Override
    public boolean isAvailable(LocalDateTime start, LocalDateTime end) {
        for (ReservationInfo r : reservations) {
            // Verificar si la reserva está activa (no cancelada ni completada)
            if (r.getStatus() != com.espacioconecta.sistemas_reservas.model.ReservationStatus.CANCELLED &&
                    r.getStatus() != com.espacioconecta.sistemas_reservas.model.ReservationStatus.COMPLETED) {
                // Verificar solapamiento
                if (r.getStartTime().isBefore(end) && r.getEndTime().isAfter(start)) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public int getTotalCapacity() {
        return space.getCapacity();
    }

    @Override
    public double getHourlyRate() {
        return space.getHourlyRate();
    }

    @Override
    public SpaceType getType() {
        return space.getType();
    }

    @Override
    public Space toSpace() {
        return space;
    }

    /**
     * Añade una reserva a este espacio.
     */
    public void addReservation(ReservationInfo reservation) {
        reservations.add(reservation);
    }

    /**
     * Obtiene todas las reservas de este espacio.
     */
    public List<ReservationInfo> getReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Clase interna para almacenar información de reservas.
     */
    public static class ReservationInfo {
        private final LocalDateTime startTime;
        private final LocalDateTime endTime;
        private final com.espacioconecta.sistemas_reservas.model.ReservationStatus status;

        public ReservationInfo(LocalDateTime startTime, LocalDateTime endTime,
                com.espacioconecta.sistemas_reservas.model.ReservationStatus status) {
            this.startTime = startTime;
            this.endTime = endTime;
            this.status = status;
        }

        public LocalDateTime getStartTime() {
            return startTime;
        }

        public LocalDateTime getEndTime() {
            return endTime;
        }

        public com.espacioconecta.sistemas_reservas.model.ReservationStatus getStatus() {
            return status;
        }
    }
}