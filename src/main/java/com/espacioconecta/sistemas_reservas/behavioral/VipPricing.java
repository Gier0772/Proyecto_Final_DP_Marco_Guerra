package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Estrategia VIP: Precio con descuento especial para clientes VIP.
 * Aplica un 10% de descuento adicional sobre el precio estándar.
 */
public class VipPricing implements PricingStrategy {

    private static final double VIP_DISCOUNT = 0.10; // 10% adicional

    @Override
    public double calculatePrice(Reservation reservation) {
        // Usar estrategia estándar como base
        StandardPricing standard = new StandardPricing();
        double baseTotal = standard.calculatePrice(reservation);

        // Aplicar descuento VIP
        double total = baseTotal * (1 - VIP_DISCOUNT);

        System.out.println("💡 Aplicado descuento VIP: " + (VIP_DISCOUNT * 100) + "%");

        return total;
    }

    @Override
    public String getStrategyName() {
        return "VIP (10% descuento adicional)";
    }
}