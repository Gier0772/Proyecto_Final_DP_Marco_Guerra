package com.espacioconecta.sistemas_reservas.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "services")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private Double cost;

    public Service(String name, String description, Double cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
    }
}