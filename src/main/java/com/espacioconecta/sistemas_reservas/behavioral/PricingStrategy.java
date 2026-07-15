package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Strategy - Interfaz que define el cálculo del precio de una reserva.
 * Cada estrategia concreta implementa una fórmula de cálculo diferente.
 */
public interface PricingStrategy {

    /**
     * Calcula el precio total de una reserva.
     * 
     * @param reservation La reserva a calcular
     * @return El precio total calculado
     */
    double calculatePrice(Reservation reservation);

    /**
     * Devuelve el nombre de la estrategia.
     */
    String getStrategyName();
}