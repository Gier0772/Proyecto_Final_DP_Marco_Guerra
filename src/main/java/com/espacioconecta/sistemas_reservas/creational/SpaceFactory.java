package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.SpaceType;

/**
 * Factory Method - Interfaz que define el método para crear espacios.
 * Cada subclase concreta implementará la creación de un tipo específico de
 * espacio.
 */
public interface SpaceFactory {

    /**
     * Método factory que crea un espacio con los parámetros dados.
     * 
     * @param name        Nombre del espacio
     * @param description Descripción del espacio
     * @param capacity    Capacidad máxima de personas
     * @param hourlyRate  Tarifa por hora
     * @return Un objeto Space del tipo específico
     */
    Space createSpace(String name, String description, Integer capacity, Double hourlyRate);

    /**
     * Método que devuelve el tipo de espacio que crea esta fábrica.
     * 
     * @return SpaceType correspondiente
     */
    SpaceType getSpaceType();
}