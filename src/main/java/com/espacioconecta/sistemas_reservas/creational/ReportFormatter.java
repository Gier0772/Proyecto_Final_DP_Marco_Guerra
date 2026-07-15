package com.espacioconecta.sistemas_reservas.creational;

import java.util.List;
import com.espacioconecta.sistemas_reservas.model.Reservation;

/**
 * Interfaz para formatear reportes según la región.
 */
public interface ReportFormatter {
    String formatReport(List<Reservation> reservations);

    String getHeader();

    String getFooter();
}