package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.structural.NotificationService;

/**
 * Abstract Factory - Interfaz para crear familias de objetos relacionados.
 * Cada región (Perú, USA, etc.) tendrá su propia implementación.
 */
public interface CoworkingFactory {

    /**
     * Crea un generador de facturas para la región.
     */
    InvoiceGenerator createInvoiceGenerator();

    /**
     * Crea un servicio de notificaciones para la región.
     */
    NotificationService createNotificationService();

    /**
     * Crea un formateador de reportes para la región.
     */
    ReportFormatter createReportFormatter();

    /**
     * Devuelve el nombre de la región.
     */
    String getRegionName();
}