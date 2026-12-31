package com.dentalmouse.backend.repository;
import java.util.Optional;

import com.dentalmouse.backend.model.Especialista;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspecialistaRepository extends JpaRepository<Especialista, Long> {

    boolean existsByUsuarioId(Long usuarioId);

    Optional<Especialista> findByUsuarioId(Long usuarioId);
}