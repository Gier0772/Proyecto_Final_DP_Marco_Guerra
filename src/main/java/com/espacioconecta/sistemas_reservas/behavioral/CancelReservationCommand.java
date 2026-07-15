package com.espacioconecta.sistemas_reservas.behavioral;

//import com.espacioconecta.sistemas_reservas.model.Reservation;//
import com.espacioconecta.sistemas_reservas.structural.CoworkingFacade;

/**
 * Command concreto - Cancelar una reserva.
 */
public class CancelReservationCommand implements ReservationCommand {

    private final CoworkingFacade facade;
    private final Long reservationId;
    private boolean executed = false;

    public CancelReservationCommand(CoworkingFacade facade, Long reservationId) {
        this.facade = facade;
        this.reservationId = reservationId;
    }

    @Override
    public void execute() {
        if (executed) {
            System.out.println("⚠️ Este comando ya fue ejecutado");
            return;
        }

        System.out.println("📝 Ejecutando comando: Cancelar reserva #" + reservationId);
        facade.cancelReservation(reservationId);
        executed = true;
        System.out.println("✅ Reserva #" + reservationId + " cancelada");
    }

    @Override
    public void undo() {
        if (!executed) {
            System.out.println("⚠️ No se puede deshacer un comando que no fue ejecutado");
            return;
        }

        System.out.println("⚠️ La operación de cancelación no se puede deshacer completamente");
        System.out.println("   Por favor, cree una nueva reserva manualmente");
    }

    @Override
    public String getOperationName() {
        return "Cancelar reserva #" + reservationId;
    }
}