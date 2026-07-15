package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/**
 * Caretaker - Gestiona los mementos de las reservas.
 * Permite guardar y restaurar estados de reservas específicas.
 */
public class ReservationCaretaker {

    // Historial de mementos por reserva
    private final Map<Long, Stack<ReservationMemento>> history = new HashMap<>();
    private final int maxHistorySize;

    public ReservationCaretaker() {
        this.maxHistorySize = 10; // Máximo 10 estados guardados por reserva
    }

    public ReservationCaretaker(int maxHistorySize) {
        this.maxHistorySize = maxHistorySize;
    }

    /**
     * Guarda el estado actual de una reserva.
     */
    public void saveState(Reservation reservation) {
        if (reservation == null || reservation.getId() == null) {
            System.out.println("⚠️ No se puede guardar el estado de una reserva nula o sin ID");
            return;
        }

        Long id = reservation.getId();
        Stack<ReservationMemento> stack = history.computeIfAbsent(id, k -> new Stack<>());

        // Limitar el tamaño del historial
        if (stack.size() >= maxHistorySize) {
            stack.remove(0); // Elimina el más antiguo
        }

        ReservationMemento memento = new ReservationMemento(reservation);
        stack.push(memento);
        System.out.println("💾 Estado guardado para reserva #" + id + " (Historial: " + stack.size() + ")");
    }

    /**
     * Restaura el último estado guardado de una reserva.
     */
    public ReservationMemento restoreLastState(Reservation reservation) {
        if (reservation == null || reservation.getId() == null) {
            System.out.println("⚠️ No se puede restaurar el estado de una reserva nula o sin ID");
            return null;
        }

        Long id = reservation.getId();
        Stack<ReservationMemento> stack = history.get(id);

        if (stack == null || stack.isEmpty()) {
            System.out.println("⚠️ No hay estados guardados para la reserva #" + id);
            return null;
        }

        ReservationMemento memento = stack.pop();
        System.out.println("↩️ Estado restaurado para reserva #" + id + " (Historial restante: " + stack.size() + ")");
        return memento;
    }

    /**
     * Restaura un estado específico de una reserva por índice.
     */
    public ReservationMemento restoreState(Reservation reservation, int index) {
        if (reservation == null || reservation.getId() == null) {
            System.out.println("⚠️ No se puede restaurar el estado de una reserva nula o sin ID");
            return null;
        }

        Long id = reservation.getId();
        Stack<ReservationMemento> stack = history.get(id);

        if (stack == null || stack.isEmpty()) {
            System.out.println("⚠️ No hay estados guardados para la reserva #" + id);
            return null;
        }

        if (index < 0 || index >= stack.size()) {
            System.out.println("⚠️ Índice inválido: " + index + " (Tamaño: " + stack.size() + ")");
            return null;
        }

        // Obtener el memento en la posición indicada (desde el final)
        ReservationMemento memento = stack.get(stack.size() - 1 - index);
        System.out.println("↩️ Estado restaurado para reserva #" + id + " (Índice: " + index + ")");
        return memento;
    }

    /**
     * Muestra el historial de una reserva.
     */
    public void showHistory(Reservation reservation) {
        if (reservation == null || reservation.getId() == null) {
            System.out.println("⚠️ No se puede mostrar el historial de una reserva nula o sin ID");
            return;
        }

        Long id = reservation.getId();
        Stack<ReservationMemento> stack = history.get(id);

        if (stack == null || stack.isEmpty()) {
            System.out.println("📜 No hay historial para la reserva #" + id);
            return;
        }

        System.out.println("\n📜 Historial de estados - Reserva #" + id + " (" + stack.size() + " estados):");
        int index = 0;
        for (int i = stack.size() - 1; i >= 0; i--) {
            ReservationMemento m = stack.get(i);
            System.out.println("   [" + (index++) + "] " + m.getStatus() + " - " + m.getSavedAt());
        }
        System.out.println();
    }

    /**
     * Limpia el historial de una reserva específica.
     */
    public void clearHistory(Reservation reservation) {
        if (reservation == null || reservation.getId() == null) {
            System.out.println("⚠️ No se puede limpiar el historial de una reserva nula o sin ID");
            return;
        }

        Long id = reservation.getId();
        Stack<ReservationMemento> stack = history.remove(id);
        if (stack != null) {
            System.out.println(
                    "🗑️ Historial limpiado para reserva #" + id + " (" + stack.size() + " estados eliminados)");
        }
    }

    /**
     * Limpia todos los historiales.
     */
    public void clearAllHistory() {
        int total = history.values().stream().mapToInt(Stack::size).sum();
        history.clear();
        System.out.println("🗑️ Todos los historiales limpiados (" + total + " estados eliminados)");
    }

    /**
     * Obtiene la cantidad de estados guardados para una reserva.
     */
    public int getHistorySize(Reservation reservation) {
        if (reservation == null || reservation.getId() == null) {
            return 0;
        }
        Stack<ReservationMemento> stack = history.get(reservation.getId());
        return stack != null ? stack.size() : 0;
    }

    /**
     * Obtiene el total de estados guardados en todo el sistema.
     */
    public int getTotalHistorySize() {
        return history.values().stream().mapToInt(Stack::size).sum();
    }
}