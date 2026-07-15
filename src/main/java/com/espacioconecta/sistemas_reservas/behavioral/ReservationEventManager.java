package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

import java.util.ArrayList;
import java.util.List;

/**
 * Sujeto/Observable - Gestiona la lista de observadores y los notifica
 * cuando una reserva cambia de estado.
 */
public class ReservationEventManager {

    private final List<ReservationObserver> observers = new ArrayList<>();

    /**
     * Registra un nuevo observador.
     */
    public void addObserver(ReservationObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
            System.out.println("📌 Observador registrado: " + observer.getClass().getSimpleName());
        }
    }

    /**
     * Elimina un observador existente.
     */
    public void removeObserver(ReservationObserver observer) {
        if (observer != null) {
            observers.remove(observer);
            System.out.println("📌 Observador eliminado: " + observer.getClass().getSimpleName());
        }
    }

    /**
     * Notifica a todos los observadores sobre un cambio en la reserva.
     */
    public void notifyObservers(Reservation reservation, String event) {
        if (observers.isEmpty()) {
            System.out.println("⚠️ No hay observadores registrados para la reserva #" + reservation.getId());
            return;
        }

        System.out.println("\n📢 Notificando cambios para reserva #" + reservation.getId() + " - Evento: " + event);
        System.out.println("   " + "=".repeat(50));

        for (ReservationObserver observer : observers) {
            observer.onReservationUpdate(reservation, event);
        }

        System.out.println("   " + "=".repeat(50));
    }

    /**
     * Devuelve la cantidad de observadores registrados.
     */
    public int getObserverCount() {
        return observers.size();
    }

    /**
     * Limpia todos los observadores.
     */
    public void clearObservers() {
        observers.clear();
        System.out.println("📌 Todos los observadores han sido eliminados");
    }
}