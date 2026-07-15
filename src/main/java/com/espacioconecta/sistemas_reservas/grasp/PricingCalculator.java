package com.espacioconecta.sistemas_reservas.grasp;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.Service;
import com.espacioconecta.sistemas_reservas.config.SystemConfig;

import java.time.Duration;
import java.time.LocalDateTime;

/**
 * GRASP - Pure Fabrication
 * 
 * Responsabilidad: Crear una clase artificial que no representa
 * un concepto del dominio, pero que mejora la cohesión y reduce
 * el acoplamiento del sistema.
 * 
 * Justificación: PricingCalculator no existe en el dominio de
 * coworking real, pero se crea para centralizar los cálculos de
 * precios, impuestos y descuentos, manteniendo alta cohesión en
 * las clases de dominio.
 */
public class PricingCalculator {

    private final SystemConfig config = SystemConfig.getInstance();

    /**
     * Calcula el costo base de una reserva según el espacio y tiempo.
     */
    public double calculateBaseCost(Space space, LocalDateTime start, LocalDateTime end) {
        long hours = Duration.between(start, end).toHours();
        if (hours <= 0)
            hours = 1;
        return space.getHourlyRate() * hours;
    }

    /**
     * Calcula el costo de los servicios adicionales.
     */
    public double calculateServicesCost(java.util.List<Service> services) {
        if (services == null || services.isEmpty()) {
            return 0.0;
        }
        return services.stream()
                .mapToDouble(Service::getCost)
                .sum();
    }

    /**
     * Calcula el subtotal de una reserva.
     */
    public double calculateSubtotal(Reservation reservation) {
        double baseCost = calculateBaseCost(
                reservation.getSpace(),
                reservation.getStartTime(),
                reservation.getEndTime());
        double servicesCost = calculateServicesCost(reservation.getServices());
        return baseCost + servicesCost;
    }

    /**
     * Calcula el impuesto de una reserva.
     */
    public double calculateTax(double subtotal) {
        return subtotal * config.getTaxRate();
    }

    /**
     * Calcula el total de una reserva (subtotal + impuestos).
     */
    public double calculateTotal(Reservation reservation) {
        double subtotal = calculateSubtotal(reservation);
        double tax = calculateTax(subtotal);
        double total = subtotal + tax;

        System.out.println("💰 [Pure Fabrication] Cálculo de precios:");
        System.out.println("   Subtotal: " + config.getCurrency() + " " + String.format("%.2f", subtotal));
        System.out.println("   Impuesto (" + (config.getTaxRate() * 100) + "%): " +
                config.getCurrency() + " " + String.format("%.2f", tax));
        System.out.println("   Total: " + config.getCurrency() + " " + String.format("%.2f", total));

        return total;
    }

    /**
     * Aplica un descuento a un monto.
     */
    public double applyDiscount(double amount, double discountPercent) {
        if (discountPercent <= 0)
            return amount;
        if (discountPercent > 1)
            discountPercent = discountPercent / 100;

        double discount = amount * discountPercent;
        double finalAmount = amount - discount;

        System.out.println("💰 [Pure Fabrication] Descuento aplicado: " +
                (discountPercent * 100) + "%");
        System.out.println("   Monto original: " + config.getCurrency() + " " +
                String.format("%.2f", amount));
        System.out.println("   Descuento: " + config.getCurrency() + " " +
                String.format("%.2f", discount));
        System.out.println("   Monto final: " + config.getCurrency() + " " +
                String.format("%.2f", finalAmount));

        return finalAmount;
    }

    /**
     * Aplica un recargo a un monto.
     */
    public double applySurcharge(double amount, double surchargePercent) {
        if (surchargePercent <= 0)
            return amount;
        if (surchargePercent > 1)
            surchargePercent = surchargePercent / 100;

        double surcharge = amount * surchargePercent;
        double finalAmount = amount + surcharge;

        System.out.println("💰 [Pure Fabrication] Recargo aplicado: " +
                (surchargePercent * 100) + "%");
        System.out.println("   Monto original: " + config.getCurrency() + " " +
                String.format("%.2f", amount));
        System.out.println("   Recargo: " + config.getCurrency() + " " +
                String.format("%.2f", surcharge));
        System.out.println("   Monto final: " + config.getCurrency() + " " +
                String.format("%.2f", finalAmount));

        return finalAmount;
    }

    /**
     * Obtiene el símbolo de la moneda configurada.
     */
    public String getCurrencySymbol() {
        return config.getCurrency();
    }
}