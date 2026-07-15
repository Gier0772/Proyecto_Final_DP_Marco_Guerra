package com.espacioconecta.sistemas_reservas.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.espacioconecta.sistemas_reservas.behavioral.ReservationMemento;

@Entity
@Table(name = "reservations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = { "client", "space", "services", "invoice" })
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "space_id", nullable = false)
    private Space space;

    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "reservation_services", joinColumns = @JoinColumn(name = "reservation_id"), inverseJoinColumns = @JoinColumn(name = "service_id"))
    private List<Service> services = new ArrayList<>();

    @Column(nullable = false)
    private Double totalCost = 0.0;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReservationStatus status;

    @OneToOne(mappedBy = "reservation", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Invoice invoice;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;

    // ============================================================
    // BUILDER PATTERN - Clase interna para construir reservas
    // ============================================================

    public static class Builder {
        private Client client;
        private Space space;
        private LocalDateTime startTime;
        private LocalDateTime endTime;
        private List<Service> services = new ArrayList<>();

        public Builder withClient(Client client) {
            this.client = client;
            return this;
        }

        public Builder withSpace(Space space) {
            this.space = space;
            return this;
        }

        public Builder withStartTime(LocalDateTime startTime) {
            this.startTime = startTime;
            return this;
        }

        public Builder withEndTime(LocalDateTime endTime) {
            this.endTime = endTime;
            return this;
        }

        public Builder withService(Service service) {
            this.services.add(service);
            return this;
        }

        public Builder withServices(List<Service> services) {
            this.services.addAll(services);
            return this;
        }

        public Reservation build() {
            // Validaciones
            if (client == null) {
                throw new IllegalStateException("El cliente es obligatorio");
            }
            if (space == null) {
                throw new IllegalStateException("El espacio es obligatorio");
            }
            if (startTime == null) {
                throw new IllegalStateException("La fecha/hora de inicio es obligatoria");
            }
            if (endTime == null) {
                throw new IllegalStateException("La fecha/hora de fin es obligatoria");
            }
            if (endTime.isBefore(startTime)) {
                throw new IllegalStateException("La hora de fin debe ser posterior a la hora de inicio");
            }

            // Crear la reserva
            Reservation reservation = new Reservation(client, space, startTime, endTime);

            // Añadir servicios si los hay
            for (Service service : services) {
                reservation.addService(service);
            }

            return reservation;
        }
    }

    // ============================================================
    // CONSTRUCTORES EXISTENTES
    // ============================================================

    public Reservation(Client client, Space space, LocalDateTime startTime, LocalDateTime endTime) {
        this.client = client;
        this.space = space;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = ReservationStatus.CREATED;
        this.createdAt = LocalDateTime.now();
        this.totalCost = 0.0;
        this.services = new ArrayList<>();
    }

    // ============================================================
    // MÉTODOS DE NEGOCIO
    // ============================================================

    public void addService(Service service) {
        this.services.add(service);
        this.totalCost = calculateTotalCost();
    }

    public void removeService(Service service) {
        this.services.remove(service);
        this.totalCost = calculateTotalCost();
    }

    public Double calculateTotalCost() {
        long hours = java.time.Duration.between(startTime, endTime).toHours();
        if (hours <= 0)
            hours = 1;

        Double baseCost = this.space.getHourlyRate() * hours;
        Double servicesCost = this.services.stream()
                .mapToDouble(Service::getCost)
                .sum();

        return baseCost + servicesCost;
    }

    public void confirm() {
        if (this.status == ReservationStatus.CREATED) {
            this.status = ReservationStatus.CONFIRMED;
            this.updatedAt = LocalDateTime.now();
        } else {
            throw new IllegalStateException("No se puede confirmar una reserva en estado: " + this.status);
        }
    }

    public void start() {
        if (this.status == ReservationStatus.CONFIRMED) {
            this.status = ReservationStatus.IN_PROGRESS;
            this.updatedAt = LocalDateTime.now();
        } else {
            throw new IllegalStateException("No se puede iniciar una reserva en estado: " + this.status);
        }
    }

    public void complete() {
        if (this.status == ReservationStatus.IN_PROGRESS) {
            this.status = ReservationStatus.COMPLETED;
            this.updatedAt = LocalDateTime.now();
        } else {
            throw new IllegalStateException("No se puede completar una reserva en estado: " + this.status);
        }
    }

    public void cancel() {
        if (this.status == ReservationStatus.CREATED || this.status == ReservationStatus.CONFIRMED) {
            this.status = ReservationStatus.CANCELLED;
            this.updatedAt = LocalDateTime.now();
        } else {
            throw new IllegalStateException("No se puede cancelar una reserva en estado: " + this.status);
        }
    }
    // ============================================================
    // MEMENTO - Métodos para guardar y restaurar estado
    // ============================================================

    /**
     * Crea un memento con el estado actual de la reserva.
     */
    public ReservationMemento createMemento() {
        return new ReservationMemento(this);
    }

    /**
     * Restaura el estado de la reserva desde un memento.
     * Nota: Este método solo restaura atributos básicos.
     * La restauración completa requiere acceso a los repositorios.
     */
    public void restoreFromMemento(ReservationMemento memento) {
        if (memento == null) {
            System.out.println("⚠️ No se puede restaurar desde un memento nulo");
            return;
        }

        System.out.println("📌 Restaurando estado de reserva #" + this.id + " desde memento");
        System.out.println("   Estado en memento: " + memento.getStatus());
        System.out.println("   Guardado en: " + memento.getSavedAt());

        // Restaurar atributos básicos
        this.startTime = memento.getStartTime();
        this.endTime = memento.getEndTime();
        this.totalCost = memento.getTotalCost();
        this.status = memento.getStatus();
        this.updatedAt = LocalDateTime.now();

        // Nota: client, space y services requieren acceso a repositorios
        // para restaurar las referencias completas. En un sistema real,
        // se usaría un servicio de restauración con inyección de dependencias.
    }
}