package com.espacioconecta.sistemas_reservas.structural;

/**
 * Abstracción - Define la interfaz para los tipos de reserva.
 * Bridge pattern - Parte de la abstracción.
 */
public abstract class ReservationType {

    protected SpaceImplementation spaceImplementation;

    public ReservationType(SpaceImplementation spaceImplementation) {
        this.spaceImplementation = spaceImplementation;
    }

    /**
     * Calcula el precio según el tipo de reserva.
     */
    public abstract double calculatePrice();

    /**
     * Obtiene la descripción del tipo de reserva.
     */
    public abstract String getDescription();

    /**
     * Obtiene la duración de la reserva.
     */
    public abstract String getDuration();

    /**
     * Cambia la implementación del espacio en tiempo de ejecución.
     */
    public void setSpaceImplementation(SpaceImplementation spaceImplementation) {
        this.spaceImplementation = spaceImplementation;
    }

    /**
     * Obtiene la implementación del espacio actual.
     */
    public SpaceImplementation getSpaceImplementation() {
        return spaceImplementation;
    }
}