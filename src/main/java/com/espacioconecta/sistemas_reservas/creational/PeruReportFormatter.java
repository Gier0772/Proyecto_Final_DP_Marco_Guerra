package com.espacioconecta.sistemas_reservas.creational;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Formateador de reportes para Perú.
 */
public class PeruReportFormatter implements ReportFormatter {

    private static final String HEADER = "REPORTE DE RESERVAS - ESPACIO CONECTA (PERÚ)";
    private static final String FOOTER = "Generado por el sistema - " + java.time.LocalDateTime.now();

    @Override
    public String formatReport(List<Reservation> reservations) {
        StringBuilder sb = new StringBuilder();
        sb.append("=".repeat(60)).append("\n");
        sb.append(HEADER).append("\n");
        sb.append("=".repeat(60)).append("\n\n");

        if (reservations.isEmpty()) {
            sb.append("No hay reservas registradas.\n");
        } else {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            for (Reservation r : reservations) {
                sb.append(String.format(
                        "ID: %d | Cliente: %s | Espacio: %s | Inicio: %s | Estado: %s | Total: S/. %.2f\n",
                        r.getId(),
                        r.getClient().getName(),
                        r.getSpace().getName(),
                        r.getStartTime().format(formatter),
                        r.getStatus(),
                        r.getTotalCost()));
            }
        }

        sb.append("\n").append(FOOTER).append("\n");
        return sb.toString();
    }

    @Override
    public String getHeader() {
        return HEADER;
    }

    @Override
    public String getFooter() {
        return FOOTER;
    }
}