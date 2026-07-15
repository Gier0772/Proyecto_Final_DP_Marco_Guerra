package com.espacioconecta.sistemas_reservas.grasp;

import com.espacioconecta.sistemas_reservas.model.Client;
import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.Service;
import com.espacioconecta.sistemas_reservas.structural.CoworkingFacade;

import java.time.LocalDateTime;
import java.util.List;

/**
 * GRASP - Controller
 * 
 * Responsabilidad: Manejar las solicitudes del sistema, delegando
 * en los objetos de dominio apropiados. Actúa como punto de entrada
 * para las operaciones del sistema.
 */
public class ReservationController {

    private final CoworkingFacade facade;

    public ReservationController(CoworkingFacade facade) {
        this.facade = facade;
    }

    /**
     * Crea una nueva reserva.
     */
    public Reservation createReservation(
            Long clientId,
            Long spaceId,
            LocalDateTime startTime,
            LocalDateTime endTime,
            List<Long> serviceIds,
            String pricingStrategy) {

        System.out.println("\n🎯 [Controller] Solicitud de creación de reserva recibida");
        return facade.createReservation(clientId, spaceId, startTime, endTime, serviceIds, pricingStrategy);
    }

    /**
     * Cancela una reserva existente.
     */
    public void cancelReservation(Long reservationId) {
        System.out.println("\n🎯 [Controller] Solicitud de cancelación de reserva #" + reservationId);
        facade.cancelReservation(reservationId);
    }

    /**
     * Inicia una reserva.
     */
    public void startReservation(Long reservationId) {
        System.out.println("\n🎯 [Controller] Solicitud de inicio de reserva #" + reservationId);
        facade.startReservation(reservationId);
    }

    /**
     * Completa una reserva.
     */
    public void completeReservation(Long reservationId) {
        System.out.println("\n🎯 [Controller] Solicitud de finalización de reserva #" + reservationId);
        facade.completeReservation(reservationId);
    }

    /**
     * Obtiene todas las reservas.
     */
    public List<Reservation> getAllReservations() {
        System.out.println("\n🎯 [Controller] Solicitud de listado de reservas");
        return facade.getAllReservations();
    }

    /**
     * Obtiene todos los espacios.
     */
    public List<Space> getAllSpaces() {
        System.out.println("\n🎯 [Controller] Solicitud de listado de espacios");
        return facade.getAllSpaces();
    }

    /**
     * Obtiene todos los servicios.
     */
    public List<Service> getAllServices() {
        System.out.println("\n🎯 [Controller] Solicitud de listado de servicios");
        return facade.getAllServices();
    }

    /**
     * Obtiene todos los clientes.
     */
    public List<Client> getAllClients() {
        System.out.println("\n🎯 [Controller] Solicitud de listado de clientes");
        return facade.getAllClients();
    }
}