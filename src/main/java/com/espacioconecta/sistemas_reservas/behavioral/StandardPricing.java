package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import java.time.Duration;

/**
 * Estrategia estándar: Precio = Tarifa por hora × Número de horas
 */
public class StandardPricing implements PricingStrategy {

    @Override
    public double calculatePrice(Reservation reservation) {
        long hours = Duration.between(reservation.getStartTime(), reservation.getEndTime()).toHours();
        if (hours <= 0)
            hours = 1; // Mínimo 1 hora

        double baseCost = reservation.getSpace().getHourlyRate() * hours;
        double servicesCost = reservation.getServices().stream()
                .mapToDouble(service -> service.getCost())
                .sum();

        return baseCost + servicesCost;
    }

    @Override
    public String getStrategyName() {
        return "Tarifa Estándar";
    }
}