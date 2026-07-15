package com.espacioconecta.sistemas_reservas.repository;

import com.espacioconecta.sistemas_reservas.model.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Service, Long> {
}