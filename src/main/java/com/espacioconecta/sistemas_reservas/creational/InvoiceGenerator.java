package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Interfaz para generar facturas según la región.
 */
public interface InvoiceGenerator {
    String generateInvoice(Reservation reservation);

    String getCurrencySymbol();

    String getTaxInfo();
}