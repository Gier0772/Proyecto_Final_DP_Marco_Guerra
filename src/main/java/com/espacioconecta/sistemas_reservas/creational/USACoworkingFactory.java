package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.structural.NotificationService;
import com.espacioconecta.sistemas_reservas.structural.EmailAdapter;

/**
 * Fábrica concreta para USA.
 * Crea objetos con formato estadounidense ($, Sales Tax, etc.).
 */
public class USACoworkingFactory implements CoworkingFactory {

    @Override
    public InvoiceGenerator createInvoiceGenerator() {
        return new USAInvoiceGenerator();
    }

    @Override
    public NotificationService createNotificationService() {
        // Usamos EmailAdapter como implementación de NotificationService
        return new EmailAdapter();
    }

    @Override
    public ReportFormatter createReportFormatter() {
        // Por ahora usamos el mismo formateador de Perú para USA,
        // pero en un caso real tendría su propio formateador
        return new PeruReportFormatter();
    }

    @Override
    public String getRegionName() {
        return "USA";
    }
}