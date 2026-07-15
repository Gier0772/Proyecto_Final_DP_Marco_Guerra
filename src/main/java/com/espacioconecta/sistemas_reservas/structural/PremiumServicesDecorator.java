package com.espacioconecta.sistemas_reservas.structural;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Decorator concreto - Añade servicios premium a una reserva.
 * Incluye: Asistente personal, Coffee break premium, Acceso a sala vip.
 */
public class PremiumServicesDecorator extends ReservationDecorator {

    private boolean hasPersonalAssistant = false;
    private boolean hasPremiumCoffee = false;
    private boolean hasVipAccess = false;

    public PremiumServicesDecorator(Reservation decoratedReservation) {
        super(decoratedReservation);
    }

    public PremiumServicesDecorator withPersonalAssistant() {
        this.hasPersonalAssistant = true;
        return this;
    }

    public PremiumServicesDecorator withPremiumCoffee() {
        this.hasPremiumCoffee = true;
        return this;
    }

    public PremiumServicesDecorator withVipAccess() {
        this.hasVipAccess = true;
        return this;
    }

    @Override
    public Double getTotalCost() {
        double premiumCost = 0.0;
        if (hasPersonalAssistant)
            premiumCost += 50.0;
        if (hasPremiumCoffee)
            premiumCost += 30.0;
        if (hasVipAccess)
            premiumCost += 40.0;

        return decoratedReservation.getTotalCost() + premiumCost;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder("Servicios Premium: ");
        if (hasPersonalAssistant)
            sb.append("Asistente Personal, ");
        if (hasPremiumCoffee)
            sb.append("Coffee Break Premium, ");
        if (hasVipAccess)
            sb.append("Acceso VIP, ");
        if (!hasPersonalAssistant && !hasPremiumCoffee && !hasVipAccess) {
            return "Sin servicios premium";
        }
        return sb.substring(0, sb.length() - 2);
    }

    @Override
    public String toString() {
        return decoratedReservation.toString() + " + " + getDescription();
    }
}