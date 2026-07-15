package com.espacioconecta.sistemas_reservas.repository;

import com.espacioconecta.sistemas_reservas.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}