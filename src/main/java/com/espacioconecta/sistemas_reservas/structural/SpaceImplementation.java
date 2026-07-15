package com.espacioconecta.sistemas_reservas.structural;

/**
 * Implementación - Define la interfaz para los espacios físicos.
 * Bridge pattern - Parte de la implementación.
 */
public interface SpaceImplementation {

    /**
     * Obtiene la tarifa por hora del espacio.
     */
    double getHourlyRate();

    /**
     * Obtiene la tarifa por día del espacio.
     */
    double getDailyRate();

    /**
     * Obtiene la tarifa por mes del espacio.
     */
    double getMonthlyRate();

    /**
     * Obtiene la capacidad máxima del espacio.
     */
    int getCapacity();

    /**
     * Obtiene la ubicación del espacio.
     */
    String getLocation();

    /**
     * Obtiene el tipo de espacio.
     */
    String getSpaceType();
}