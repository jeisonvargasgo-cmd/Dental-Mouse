package com.dentalmouse.backend.repository;

import com.dentalmouse.backend.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CitaRepository
        extends JpaRepository<Cita, Long>, JpaSpecificationExecutor<Cita> {
}
