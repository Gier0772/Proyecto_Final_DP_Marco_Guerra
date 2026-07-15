package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;

/**
 * Estado: Reserva confirmada, espacio bloqueado.
 */
public class ConfirmedState implements ReservationState {

    @Override
    public void confirm(Reservation reservation) {
        throw new IllegalStateException("La reserva ya está confirmada");
    }

    @Override
    public void start(Reservation reservation) {
        if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
            // ✅ VALIDACIONES DE TIEMPO COMENTADAS PARA PROPÓSITOS DE DEMOSTRACIÓN
            // (En un sistema real, se descomentarían para respetar reglas de negocio)

            /*
             * java.time.LocalDateTime now = java.time.LocalDateTime.now();
             * java.time.LocalDateTime start = reservation.getStartTime();
             * java.time.LocalDateTime end = reservation.getEndTime();
             * 
             * if (now.isBefore(start.minusMinutes(15))) {
             * throw new
             * IllegalStateException("Demasiado temprano para iniciar la reserva (máximo 15 min antes)"
             * );
             * }
             * if (now.isAfter(end)) {
             * throw new IllegalStateException("La reserva ya debería haber terminado");
             * }
             */

            reservation.setStatus(ReservationStatus.IN_PROGRESS);
            System.out.println("🚀 Reserva en progreso: " + reservation.getId());
        } else {
            throw new IllegalStateException("No se puede iniciar una reserva en estado: " + reservation.getStatus());
        }
    }

    @Override
    public void complete(Reservation reservation) {
        throw new IllegalStateException("No se puede completar una reserva que no está en progreso");
    }

    @Override
    public void cancel(Reservation reservation) {
        if (reservation.getStatus() == ReservationStatus.CONFIRMED) {
            reservation.setStatus(ReservationStatus.CANCELLED);
            System.out.println("❌ Reserva cancelada (CONFIRMED): " + reservation.getId());
        } else {
            throw new IllegalStateException("No se puede cancelar una reserva en estado: " + reservation.getStatus());
        }
    }

    @Override
    public String getStateName() {
        return "CONFIRMED";
    }
}