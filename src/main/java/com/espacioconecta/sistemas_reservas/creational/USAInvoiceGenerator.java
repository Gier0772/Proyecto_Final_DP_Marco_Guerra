package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import java.time.format.DateTimeFormatter;

/**
 * Generador de facturas para USA (formato $, Sales Tax).
 */
public class USAInvoiceGenerator implements InvoiceGenerator {

    private static final String CURRENCY = "$";
    private static final double TAX_RATE = 0.08;
    private static final String TAX_NAME = "Sales Tax";

    @Override
    public String generateInvoice(Reservation reservation) {
        double subtotal = reservation.getTotalCost();
        double tax = subtotal * TAX_RATE;
        double total = subtotal + tax;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm");

        return String.format("""
                ================================================
                INVOICE - ESPACIO CONECTA (USA)
                ================================================
                Reservation #: %d
                Customer: %s
                Space: %s
                Date: %s
                -------------------------------------------------
                Subtotal:    %s %.2f
                Sales Tax:   %s %.2f
                -------------------------------------------------
                TOTAL:       %s %.2f
                ================================================
                """,
                reservation.getId(),
                reservation.getClient().getName(),
                reservation.getSpace().getName(),
                reservation.getStartTime().format(formatter),
                CURRENCY, subtotal,
                CURRENCY, tax,
                CURRENCY, total);
    }

    @Override
    public String getCurrencySymbol() {
        return CURRENCY;
    }

    @Override
    public String getTaxInfo() {
        return TAX_NAME + " 8%";
    }
}