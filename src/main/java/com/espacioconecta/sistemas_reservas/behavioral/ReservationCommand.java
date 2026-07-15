package com.espacioconecta.sistemas_reservas.behavioral;

/**
 * Command - Interfaz que define la ejecución y deshacer de una operación.
 */
public interface ReservationCommand {

    /**
     * Ejecuta la operación.
     */
    void execute();

    /**
     * Deshace la operación (rollback).
     */
    void undo();

    /**
     * Obtiene el nombre de la operación.
     */
    String getOperationName();
}