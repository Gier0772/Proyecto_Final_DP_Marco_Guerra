package com.espacioconecta.sistemas_reservas.repository;

import com.espacioconecta.sistemas_reservas.model.Space;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpaceRepository extends JpaRepository<Space, Long> {
}