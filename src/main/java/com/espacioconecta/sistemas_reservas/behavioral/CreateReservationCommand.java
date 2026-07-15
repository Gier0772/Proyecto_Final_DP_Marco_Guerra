package com.espacioconecta.sistemas_reservas.behavioral;

import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.structural.CoworkingFacade;

/**
 * Command concreto - Crear una reserva.
 */
public class CreateReservationCommand implements ReservationCommand {

    private final CoworkingFacade facade;
    private final Long clientId;
    private final Long spaceId;
    private final java.time.LocalDateTime startTime;
    private final java.time.LocalDateTime endTime;
    private final java.util.List<Long> serviceIds;
    private final String pricingStrategyType;
    private Reservation createdReservation;
    private boolean executed = false;

    public CreateReservationCommand(CoworkingFacade facade,
            Long clientId,
            Long spaceId,
            java.time.LocalDateTime startTime,
            java.time.LocalDateTime endTime,
            java.util.List<Long> serviceIds,
            String pricingStrategyType) {
        this.facade = facade;
        this.clientId = clientId;
        this.spaceId = spaceId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.serviceIds = serviceIds;
        this.pricingStrategyType = pricingStrategyType;
    }

    @Override
    public void execute() {
        if (executed) {
            System.out.println("⚠️ Este comando ya fue ejecutado");
            return;
        }

        System.out.println("📝 Ejecutando comando: Crear reserva");
        createdReservation = facade.createReservation(
                clientId, spaceId, startTime, endTime, serviceIds, pricingStrategyType);
        executed = true;
        System.out.println("✅ Reserva creada con ID: " + createdReservation.getId());
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("⚠️ No se puede deshacer un comando que no fue ejecutado");
            return;
        }

        if (createdReservation == null) {
            System.out.println("⚠️ No hay reserva para deshacer");
            return;
        }

        System.out.println("↩️ Deshaciendo comando: Crear reserva");
        // Cancelar la reserva creada
        facade.cancelReservation(createdReservation.getId());
        System.out.println("✅ Reserva cancelada (undo): " + createdReservation.getId());
        executed = false;
    }

    @Override
    public String getOperationName() {
        return "Crear reserva para cliente #" + clientId + " en espacio #" + spaceId;
    }
}