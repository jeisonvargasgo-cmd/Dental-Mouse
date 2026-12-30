package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.HorarioGenerarRequest;
import com.dentalmouse.backend.dto.HorarioRequest;
import com.dentalmouse.backend.dto.HorarioResponse;
import com.dentalmouse.backend.exception.ConflictoException;
import com.dentalmouse.backend.exception.RecursoNoEncontradoException;
import com.dentalmouse.backend.exception.SolicitudInvalidaException;
import com.dentalmouse.backend.model.Especialista;
import com.dentalmouse.backend.model.EstadoHorario;
import com.dentalmouse.backend.model.Horario;
import com.dentalmouse.backend.repository.EspecialistaRepository;
import com.dentalmouse.backend.repository.HorarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HorarioService {

    private final HorarioRepository repository;
    private final EspecialistaRepository especialistaRepository;

    @Transactional(readOnly = true)
    public List<HorarioResponse> listar(Long especialistaId, LocalDate fecha, EstadoHorario estado) {
        Specification<Horario> spec = (root, query, cb) -> cb.conjunction();
        if (especialistaId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("especialista").get("id"), especialistaId));
        }
        if (fecha != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("fecha"), fecha));
        }
        if (estado != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("estado"), estado));
        }
        return repository.findAll(spec, Sort.by("fecha", "horaInicio")).stream()
                .map(HorarioResponse::de)
                .toList();
    }

    @Transactional(readOnly = true)
    public HorarioResponse buscar(Long id) {
        return HorarioResponse.de(obtener(id));
    }

    @Transactional
    public HorarioResponse crear(HorarioRequest r) {
        validarRango(r.horaInicio(), r.horaFin());
        Especialista esp = obtenerEspecialista(r.especialistaId());
        validarSinSolapamiento(esp.getId(), r.fecha(), r.horaInicio(), r.horaFin());

        Horario h = nuevo(esp, r.fecha(), r.horaInicio(), r.horaFin());
        return HorarioResponse.de(repository.save(h));
    }

    @Transactional
    public List<HorarioResponse> generar(HorarioGenerarRequest r) {
        validarRango(r.horaInicio(), r.horaFin());
        Especialista esp = obtenerEspecialista(r.especialistaId());
        validarSinSolapamiento(esp.getId(), r.fecha(), r.horaInicio(), r.horaFin());

        long totalMinutos = Duration.between(r.horaInicio(), r.horaFin()).toMinutes();
        int cantidad = (int) (totalMinutos / r.duracionMin());
        if (cantidad == 0) {
            throw new SolicitudInvalidaException(
                    "El rango es menor que la duración de una franja");
        }

        List<Horario> franjas = new ArrayList<>();
        for (int i = 0; i < cantidad; i++) {
            LocalTime inicio = r.horaInicio().plusMinutes((long) i * r.duracionMin());
            LocalTime fin = inicio.plusMinutes(r.duracionMin());
            franjas.add(nuevo(esp, r.fecha(), inicio, fin));
        }
        return repository.saveAll(franjas).stream().map(HorarioResponse::de).toList();
    }

    @Transactional
    public void eliminar(Long id) {
        Horario h = obtener(id);
        if (h.getEstado() == EstadoHorario.OCUPADO) {
            throw new ConflictoException("No se puede eliminar un horario ocupado");
        }
        repository.delete(h);
    }

    private Horario nuevo(Especialista esp, LocalDate fecha, LocalTime inicio, LocalTime fin) {
        Horario h = new Horario();
        h.setEspecialista(esp);
        h.setFecha(fecha);
        h.setHoraInicio(inicio);
        h.setHoraFin(fin);
        h.setEstado(EstadoHorario.LIBRE);
        return h;
    }

    private void validarRango(LocalTime inicio, LocalTime fin) {
        if (!fin.isAfter(inicio)) {
            throw new SolicitudInvalidaException(
                    "La hora de fin debe ser posterior a la hora de inicio");
        }
    }

    private void validarSinSolapamiento(Long especialistaId, LocalDate fecha,
                                        LocalTime inicio, LocalTime fin) {
        if (repository.existeSolapamiento(especialistaId, fecha, inicio, fin)) {
            throw new ConflictoException(
                    "El especialista ya tiene horarios que se solapan en ese rango");
        }
    }

    private Especialista obtenerEspecialista(Long id) {
        return especialistaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Especialista no encontrado con id " + id));
    }

    private Horario obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Horario no encontrado con id " + id));
    }
}