package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.HistorialRequest;
import com.dentalmouse.backend.dto.HistorialResponse;
import com.dentalmouse.backend.dto.HistorialUpdateRequest;
import com.dentalmouse.backend.exception.ConflictoException;
import com.dentalmouse.backend.exception.RecursoNoEncontradoException;
import com.dentalmouse.backend.model.Cita;
import com.dentalmouse.backend.model.EstadoCita;
import com.dentalmouse.backend.model.HistorialClinico;
import com.dentalmouse.backend.repository.CitaRepository;
import com.dentalmouse.backend.repository.HistorialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HistorialService {

    private final HistorialRepository repository;
    private final CitaRepository citaRepository;

    @Transactional(readOnly = true)
    public List<HistorialResponse> listar(Long pacienteId) {
        List<HistorialClinico> lista = (pacienteId == null)
                ? repository.findAll(Sort.by(Sort.Direction.DESC, "creadoEn"))
                : repository.findByCitaPacienteIdOrderByCreadoEnDesc(pacienteId);
        return lista.stream().map(HistorialResponse::de).toList();
    }

    @Transactional(readOnly = true)
    public HistorialResponse buscar(Long id) {
        return HistorialResponse.de(obtener(id));
    }

    @Transactional
    public HistorialResponse crear(HistorialRequest r) {
        Cita cita = citaRepository.findById(r.citaId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cita no encontrada con id " + r.citaId()));
        if (cita.getEstado() != EstadoCita.ATENDIDA) {
            throw new ConflictoException(
                    "Solo se puede registrar historial de una cita atendida");
        }
        if (repository.existsByCitaId(cita.getId())) {
            throw new ConflictoException("La cita ya tiene un historial clínico");
        }

        HistorialClinico h = new HistorialClinico();
        h.setCita(cita);
        h.setDiagnostico(r.diagnostico());
        h.setProcedimiento(r.procedimiento());
        h.setNotas(r.notas());
        h.setCreadoEn(LocalDateTime.now());
        return HistorialResponse.de(repository.save(h));
    }

    @Transactional
    public HistorialResponse actualizar(Long id, HistorialUpdateRequest r) {
        HistorialClinico h = obtener(id);
        h.setDiagnostico(r.diagnostico());
        h.setProcedimiento(r.procedimiento());
        h.setNotas(r.notas());
        return HistorialResponse.de(h);
    }

    @Transactional
    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    private HistorialClinico obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Historial no encontrado con id " + id));
    }
}