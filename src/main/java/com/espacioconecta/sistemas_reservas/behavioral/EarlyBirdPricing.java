package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * Estrategia de reserva anticipada: 15% de descuento si se reserva con más de 7
 * días de anticipación.
 */
public class EarlyBirdPricing implements PricingStrategy {

    private static final double DISCOUNT_PERCENT = 0.15; // 15%
    private static final long DAYS_IN_ADVANCE = 7;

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

        // Verificar si es reserva anticipada
        LocalDateTime now = LocalDateTime.now();
        long daysBetween = Duration.between(now, reservation.getStartTime()).toDays();

        if (daysBetween >= DAYS_IN_ADVANCE) {
            total = total * (1 - DISCOUNT_PERCENT);
            System.out.println("💡 Aplicado descuento Early Bird: " + (DISCOUNT_PERCENT * 100) + "%");
        }

        return total;
    }

    @Override
    public String getStrategyName() {
        return "Reserva Anticipada (15% descuento)";
    }
}