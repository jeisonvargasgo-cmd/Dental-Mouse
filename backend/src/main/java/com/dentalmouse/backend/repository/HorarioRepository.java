package com.dentalmouse.backend.repository;

import com.dentalmouse.backend.model.Horario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalTime;

public interface HorarioRepository
        extends JpaRepository<Horario, Long>, JpaSpecificationExecutor<Horario> {

    @Query("""
            select count(h) > 0 from Horario h
            where h.especialista.id = :especialistaId
              and h.fecha = :fecha
              and h.horaInicio < :fin
              and h.horaFin > :inicio
            """)
    boolean existeSolapamiento(@Param("especialistaId") Long especialistaId,
                               @Param("fecha") LocalDate fecha,
                               @Param("inicio") LocalTime inicio,
                               @Param("fin") LocalTime fin);
}