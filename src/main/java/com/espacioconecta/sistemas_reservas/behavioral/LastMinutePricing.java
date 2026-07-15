package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Estrategia de última hora: 25% de recargo si se reserva con menos de 24 horas
 * de anticipación.
 */
public class LastMinutePricing implements PricingStrategy {

    private static final double SURCHARGE_PERCENT = 0.25; // 25%
    private static final long HOURS_LIMIT = 24;

    @Override
    public double calculatePrice(Reservation reservation) {
        // Calcular precio base
        long hours = Duration.between(reservation.getStartTime(), reservation.getEndTime()).toHours();
        if (hours <= 0)
            hours = 1;

        double baseCost = reservation.getSpace().getHourlyRate() * hours;
        double servicesCost = reservation.getServices().stream()
                .mapToDouble(service -> service.getCost())
                .sum();

        double total = baseCost + servicesCost;

        // Verificar si es reserva de última hora
        LocalDateTime now = LocalDateTime.now();
        long hoursBetween = Duration.between(now, reservation.getStartTime()).toHours();

        if (hoursBetween <= HOURS_LIMIT && hoursBetween > 0) {
            total = total * (1 + SURCHARGE_PERCENT);
            System.out.println("💡 Aplicado recargo Last Minute: +" + (SURCHARGE_PERCENT * 100) + "%");
        }

        return total;
    }

    @Override
    public String getStrategyName() {
        return "Última Hora (+25% recargo)";
    }
}