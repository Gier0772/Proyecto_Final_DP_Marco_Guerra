package com.espacioconecta.sistemas_reservas.repository;

import com.espacioconecta.sistemas_reservas.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}