package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import java.time.format.DateTimeFormatter;

/**
 * Generador de facturas para Perú (formato S/., IGV 18%).
 */
public class PeruInvoiceGenerator implements InvoiceGenerator {

    private static final String CURRENCY = "S/.";
    private static final double TAX_RATE = 0.18;
    private static final String TAX_NAME = "IGV";

    @Override
    public String generateInvoice(Reservation reservation) {
        double subtotal = reservation.getTotalCost();
        double tax = subtotal * TAX_RATE;
        double total = subtotal + tax;

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return String.format("""
                ================================================
                FACTURA - ESPACIO CONECTA (PERÚ)
                ================================================
                N° Reserva: %d
                Cliente: %s
                Espacio: %s
                Fecha: %s
                -------------------------------------------------
                Subtotal:   %s %.2f
                %s (18%%):   %s %.2f
                -------------------------------------------------
                TOTAL:      %s %.2f
                ================================================
                """,
                reservation.getId(),
                reservation.getClient().getName(),
                reservation.getSpace().getName(),
                reservation.getStartTime().format(formatter),
                CURRENCY, subtotal,
                TAX_NAME, CURRENCY, tax,
                CURRENCY, total);
    }

    @Override
    public String getCurrencySymbol() {
        return CURRENCY;
    }

    @Override
    public String getTaxInfo() {
        return TAX_NAME + " 18%";
    }
}