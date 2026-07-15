package com.espacioconecta.sistemas_reservas.grasp;

import com.espacioconecta.sistemas_reservas.model.Client;
import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.Service;

import java.time.LocalDateTime;
import java.util.List;

/**
 * GRASP - Creator
 * 
 * Responsabilidad: Determinar qué clase debe ser responsable de crear
 * instancias de otra clase. Se basa en la relación de contención o agregación.
 * 
 * Justificación: ReservationCreator tiene la información necesaria
 * (client, space, services) para crear una reserva, por lo que es
 * el candidato natural para ser el creador.
 */
public class ReservationCreator {

    /**
     * Crea una reserva utilizando el patrón Builder.
     * Esta clase es el Creator porque contiene o agrega
     * los objetos necesarios para la creación.
     */
    public Reservation createReservation(
            Client client,
            Space space,
            LocalDateTime startTime,
            LocalDateTime endTime,
            List<Service> services) {

        System.out.println("\n🔨 [Creator] Construyendo nueva reserva");

        Reservation.Builder builder = new Reservation.Builder()
                .withClient(client)
                .withSpace(space)
                .withStartTime(startTime)
                .withEndTime(endTime);

        // Añadir servicios si existen
        if (services != null) {
            for (Service service : services) {
                builder.withService(service);
                System.out.println("   📌 Servicio añadido: " + service.getName());
            }
        }

        Reservation reservation = builder.build();
        System.out.println("✅ [Creator] Reserva construida correctamente");
        return reservation;
    }

    /**
     * Crea una reserva con servicios opcionales.
     */
    public Reservation createReservation(
            Client client,
            Space space,
            LocalDateTime startTime,
            LocalDateTime endTime) {
        return createReservation(client, space, startTime, endTime, null);
    }
}