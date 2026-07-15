package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Contexto para el patrón Strategy.
 * Permite cambiar la estrategia de cálculo de precios en tiempo de ejecución.
 */
public class PricingContext {

    private PricingStrategy strategy;

    /**
     * Constructor que recibe la estrategia inicial.
     */
    public PricingContext(PricingStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Cambia la estrategia de cálculo en tiempo de ejecución.
     */
    public void setStrategy(PricingStrategy strategy) {
        this.strategy = strategy;
        System.out.println("📌 Estrategia cambiada a: " + strategy.getStrategyName());
    }

    /**
     * Calcula el precio usando la estrategia actual.
     */
    public double calculatePrice(Reservation reservation) {
        if (strategy == null) {
            throw new IllegalStateException("No hay una estrategia configurada");
        }
        return strategy.calculatePrice(reservation);
    }

    /**
     * Devuelve el nombre de la estrategia actual.
     */
    public String getCurrentStrategyName() {
        return strategy != null ? strategy.getStrategyName() : "Sin estrategia";
    }
}