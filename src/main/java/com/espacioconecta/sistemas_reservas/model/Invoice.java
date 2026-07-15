package com.espacioconecta.sistemas_reservas.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reservation_id", nullable = false)
    private Reservation reservation;

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private LocalDateTime issueDate;

    @Column(nullable = false)
    private String paymentStatus;

    @Column
    private String paymentMethod;

    public Invoice(Reservation reservation, Double amount) {
        this.reservation = reservation;
        this.amount = amount;
        this.issueDate = LocalDateTime.now();
        this.paymentStatus = "PENDING";
    }

    public void markAsPaid(String paymentMethod) {
        this.paymentStatus = "PAID";
        this.paymentMethod = paymentMethod;
    }
}