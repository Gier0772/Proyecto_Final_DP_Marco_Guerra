package com.espacioconecta.sistemas_reservas.grasp;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;
import com.espacioconecta.sistemas_reservas.model.Space;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * GRASP - Information Expert
 * 
 * Responsabilidad: Asignar una responsabilidad a la clase que posee
 * la información necesaria para cumplir con esa responsabilidad.
 * 
 * Justificación: SpaceExpert tiene acceso a las reservas del espacio,
 * por lo que es el experto en determinar su disponibilidad.
 */
public class SpaceExpert {

    private final Space space;
    private final List<Reservation> reservations = new ArrayList<>();

    public SpaceExpert(Space space) {
        this.space = space;
    }

    /**
     * Verifica si el espacio está disponible en un rango de tiempo.
     * Esta responsabilidad se asigna a SpaceExpert porque tiene
     * la información necesaria (reservas del espacio).
     */
    public boolean isAvailable(LocalDateTime start, LocalDateTime end) {
        System.out.println("\n🔍 [Information Expert] Verificando disponibilidad de: " + space.getName());

        for (Reservation reservation : reservations) {
            // Verificar solo reservas activas (no canceladas ni completadas)
            if (reservation.getStatus() == ReservationStatus.CANCELLED ||
                    reservation.getStatus() == ReservationStatus.COMPLETED) {
                continue;
            }

            // Verificar solapamiento
            boolean overlaps = reservation.getStartTime().isBefore(end) &&
                    reservation.getEndTime().isAfter(start);

            if (overlaps) {
                System.out.println("   ❌ Espacio ocupado: " + reservation.getStartTime() +
                        " - " + reservation.getEndTime());
                return false;
            }
        }

        System.out.println("   ✅ Espacio disponible");
        return true;
    }

    /**
     * Obtiene todas las reservas activas del espacio.
     */
    public List<Reservation> getActiveReservations() {
        List<Reservation> active = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getStatus() != ReservationStatus.CANCELLED &&
                    r.getStatus() != ReservationStatus.COMPLETED) {
                active.add(r);
            }
        }
        return active;
    }

    /**
     * Añade una reserva al espacio.
     */
    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
        System.out.println("📌 [Information Expert] Reserva añadida a: " + space.getName());
    }

    /**
     * Obtiene el espacio.
     */
    public Space getSpace() {
        return space;
    }

    /**
     * Obtiene todas las reservas (incluyendo históricas).
     */
    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations);
    }

    /**
     * Obtiene la cantidad de reservas activas.
     */
    public int getActiveReservationCount() {
        return getActiveReservations().size();
    }
}