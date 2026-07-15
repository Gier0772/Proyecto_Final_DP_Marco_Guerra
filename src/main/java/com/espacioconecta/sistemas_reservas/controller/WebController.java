package com.espacioconecta.sistemas_reservas.controller;

import com.espacioconecta.sistemas_reservas.model.Client;
import com.espacioconecta.sistemas_reservas.model.Reservation;
import com.espacioconecta.sistemas_reservas.model.ReservationStatus;
import com.espacioconecta.sistemas_reservas.model.Space;
import com.espacioconecta.sistemas_reservas.model.Service;
import com.espacioconecta.sistemas_reservas.structural.CoworkingFacade;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.espacioconecta.sistemas_reservas.creational.InvoiceGenerator;
import com.espacioconecta.sistemas_reservas.creational.PeruCoworkingFactory;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class WebController {

    private final CoworkingFacade facade;

    public WebController(CoworkingFacade facade) {
        this.facade = facade;
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Space> spaces = facade.getAllSpaces();
        List<Reservation> reservations = facade.getAllReservationsWithDetails();
        List<Client> clients = facade.getAllClients();
        List<Service> services = facade.getAllServices();

        model.addAttribute("spaces", spaces);
        model.addAttribute("reservations", reservations);
        model.addAttribute("clients", clients);
        model.addAttribute("services", services);
        model.addAttribute("pageTitle", "Espacio Conecta - Inicio");

        return "index";
    }

    @GetMapping("/reservas/nueva")
    public String showCreateForm(Model model) {
        model.addAttribute("spaces", facade.getAllSpaces());
        model.addAttribute("clients", facade.getAllClients());
        model.addAttribute("services", facade.getAllServices());
        model.addAttribute("pageTitle", "Nueva Reserva");
        return "create-reservation";
    }

    @PostMapping("/reservas/crear")
    public String createReservation(
            @RequestParam(required = false) Long clientId,
            @RequestParam(required = false) Long spaceId,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String startTime,
            @RequestParam(defaultValue = "1") int durationHours,
            @RequestParam(required = false) List<Long> serviceIds,
            @RequestParam(defaultValue = "standard") String pricingStrategy,
            Model model) {

        // Validaciones existentes...
        if (clientId == null) {
            model.addAttribute("error", "❌ Debes seleccionar un cliente");
            return prepareCreateForm(model);
        }
        if (spaceId == null) {
            model.addAttribute("error", "❌ Debes seleccionar un espacio");
            return prepareCreateForm(model);
        }
        if (startDate == null || startDate.isEmpty()) {
            model.addAttribute("error", "❌ Debes seleccionar una fecha");
            return prepareCreateForm(model);
        }
        if (startTime == null || startTime.isEmpty()) {
            model.addAttribute("error", "❌ Debes seleccionar una hora");
            return prepareCreateForm(model);
        }

        try {
            LocalDateTime startDateTime = LocalDateTime.parse(startDate + "T" + startTime);
            LocalDateTime endDateTime = startDateTime.plusHours(durationHours);

            // Validación de fecha pasada
            if (startDateTime.isBefore(LocalDateTime.now())) {
                model.addAttribute("error", "❌ No se pueden crear reservas en fechas u horas pasadas");
                return prepareCreateForm(model);
            }

            // Crear la reserva
            Reservation reservation = facade.createReservation(
                    clientId,
                    spaceId,
                    startDateTime,
                    endDateTime,
                    serviceIds,
                    pricingStrategy);

            // ✅ GENERAR FACTURA
            InvoiceGenerator invoiceGenerator = new PeruCoworkingFactory().createInvoiceGenerator();
            String invoiceText = invoiceGenerator.generateInvoice(reservation);

            model.addAttribute("message", "✅ Reserva creada exitosamente con ID: " + reservation.getId());
            model.addAttribute("reservation", reservation);
            model.addAttribute("invoice", invoiceText); // ← Pasar factura al modelo

        } catch (Exception e) {
            model.addAttribute("error", "❌ Error al crear la reserva: " + e.getMessage());
        }

        return prepareCreateForm(model);
    }

    private String prepareCreateForm(Model model) {
        model.addAttribute("spaces", facade.getAllSpaces());
        model.addAttribute("clients", facade.getAllClients());
        model.addAttribute("services", facade.getAllServices());
        model.addAttribute("pageTitle", "Nueva Reserva");
        return "create-reservation";
    }

    @PostMapping("/reservas/cancelar/{id}")
    public String cancelReservation(@PathVariable Long id, Model model) {
        try {
            facade.cancelReservation(id);
            model.addAttribute("message", "✅ Reserva #" + id + " cancelada exitosamente");
        } catch (Exception e) {
            model.addAttribute("error", "❌ Error al cancelar la reserva: " + e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/reservas/iniciar/{id}")
    public String startReservation(@PathVariable Long id, Model model) {
        try {
            facade.startReservation(id);
            model.addAttribute("message", "✅ Reserva #" + id + " iniciada");
        } catch (Exception e) {
            model.addAttribute("error", "❌ Error al iniciar la reserva: " + e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/reservas/completar/{id}")
    public String completeReservation(@PathVariable Long id, Model model) {
        try {
            facade.completeReservation(id);
            model.addAttribute("message", "✅ Reserva #" + id + " completada");
        } catch (Exception e) {
            model.addAttribute("error", "❌ Error al completar la reserva: " + e.getMessage());
        }
        return "redirect:/";
    }

    @GetMapping("/reservas")
    public String listReservations(Model model) {
        List<Reservation> reservations = facade.getAllReservationsWithDetails();

        // Calcular estadísticas por estado
        // long createdCount = reservations.stream().filter(r -> r.getStatus() ==
        // ReservationStatus.CREATED).count();
        long confirmedCount = reservations.stream().filter(r -> r.getStatus() == ReservationStatus.CONFIRMED).count();
        long inProgressCount = reservations.stream().filter(r -> r.getStatus() == ReservationStatus.IN_PROGRESS)
                .count();
        long completedCount = reservations.stream().filter(r -> r.getStatus() == ReservationStatus.COMPLETED).count();
        long cancelledCount = reservations.stream().filter(r -> r.getStatus() == ReservationStatus.CANCELLED).count();

        model.addAttribute("reservations", reservations);
        // model.addAttribute("createdCount", createdCount);
        model.addAttribute("confirmedCount", confirmedCount);
        model.addAttribute("inProgressCount", inProgressCount);
        model.addAttribute("completedCount", completedCount);
        model.addAttribute("cancelledCount", cancelledCount);
        model.addAttribute("pageTitle", "Lista de Reservas");
        return "my-reservations";
    }
}