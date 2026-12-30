package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.CitaRequest;
import com.dentalmouse.backend.dto.CitaResponse;
import com.dentalmouse.backend.exception.ConflictoException;
import com.dentalmouse.backend.exception.RecursoNoEncontradoException;
import com.dentalmouse.backend.exception.SolicitudInvalidaException;
import com.dentalmouse.backend.model.*;
import com.dentalmouse.backend.repository.CitaRepository;
import com.dentalmouse.backend.repository.HorarioRepository;
import com.dentalmouse.backend.repository.TratamientoRepository;
import com.dentalmouse.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CitaService {

    private final CitaRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final HorarioRepository horarioRepository;
    private final TratamientoRepository tratamientoRepository;

    @Transactional(readOnly = true)
    public List<CitaResponse> listar(Long pacienteId, Long especialistaId, EstadoCita estado) {
        Specification<Cita> spec = (root, query, cb) -> cb.conjunction();
        if (pacienteId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("paciente").get("id"), pacienteId));
        }
        if (especialistaId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("horario").get("especialista").get("id"), especialistaId));
        }
        if (estado != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("estado"), estado));
        }
        return repository.findAll(spec, Sort.by("horario.fecha", "horario.horaInicio")).stream()
                .map(CitaResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public CitaResponse buscar(Long id) {
        return CitaResponse.de(obtener(id));
    }

    @Transactional
    public CitaResponse crear(CitaRequest r) {
        Usuario paciente = usuarioRepository.findById(r.pacienteId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Paciente no encontrado con id " + r.pacienteId()));
        if (paciente.getRol() != Rol.PACIENTE) {
            throw new ConflictoException("El usuario no tiene el rol PACIENTE");
        }

        Tratamiento tratamiento = tratamientoRepository.findById(r.tratamientoId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Tratamiento no encontrado con id " + r.tratamientoId()));

        Horario horario = horarioRepository.buscarParaActualizar(r.horarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Horario no encontrado con id " + r.horarioId()));

        if (horario.getEstado() != EstadoHorario.LIBRE) {
            throw new ConflictoException("El horario ya está ocupado");
        }
        if (LocalDateTime.of(horario.getFecha(), horario.getHoraInicio())
                .isBefore(LocalDateTime.now())) {
            throw new SolicitudInvalidaException("No se puede reservar un horario que ya pasó");
        }

        horario.setEstado(EstadoHorario.OCUPADO);

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setHorario(horario);
        cita.setTratamiento(tratamiento);
        cita.setMotivo(r.motivo());
        cita.setEstado(EstadoCita.PENDIENTE);
        return CitaResponse.de(repository.save(cita));
    }

    @Transactional
    public CitaResponse confirmar(Long id) {
        Cita cita = obtener(id);
        if (cita.getEstado() != EstadoCita.PENDIENTE) {
            throw new ConflictoException("Solo se puede confirmar una cita pendiente");
        }
        cita.setEstado(EstadoCita.CONFIRMADA);
        return CitaResponse.de(cita);
    }

    @Transactional
    public CitaResponse cancelar(Long id) {
        Cita cita = obtener(id);
        if (cita.getEstado() != EstadoCita.PENDIENTE
                && cita.getEstado() != EstadoCita.CONFIRMADA) {
            throw new ConflictoException(
                    "Solo se puede cancelar una cita pendiente o confirmada");
        }
        cita.setEstado(EstadoCita.CANCELADA);
        cita.getHorario().setEstado(EstadoHorario.LIBRE);
        return CitaResponse.de(cita);
    }

    @Transactional
    public CitaResponse atender(Long id) {
        Cita cita = obtener(id);
        if (cita.getEstado() != EstadoCita.CONFIRMADA) {
            throw new ConflictoException("Solo se puede atender una cita confirmada");
        }
        cita.setEstado(EstadoCita.ATENDIDA);
        return CitaResponse.de(cita);
    }

    private Cita obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Cita no encontrada con id " + id));
    }
}