package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.structural.NotificationService;
import com.espacioconecta.sistemas_reservas.structural.EmailAdapter;

/**
 * Fábrica concreta para Perú.
 * Crea objetos con formato peruano (S/., IGV, etc.).
 */
public class PeruCoworkingFactory implements CoworkingFactory {

    @Override
    public InvoiceGenerator createInvoiceGenerator() {
        return new PeruInvoiceGenerator();
    }

    @Override
    public NotificationService createNotificationService() {
        // Usamos EmailAdapter como implementación de NotificationService
        return new EmailAdapter();
    }

    @Override
    public ReportFormatter createReportFormatter() {
        return new PeruReportFormatter();
    }

    @Override
    public String getRegionName() {
        return "Perú";
    }
}