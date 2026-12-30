package com.dentalmouse.backend.repository;

import com.dentalmouse.backend.model.HistorialClinico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistorialRepository extends JpaRepository<HistorialClinico, Long> {

    boolean existsByCitaId(Long citaId);

    List<HistorialClinico> findByCitaPacienteIdOrderByCreadoEnDesc(Long pacienteId);
}