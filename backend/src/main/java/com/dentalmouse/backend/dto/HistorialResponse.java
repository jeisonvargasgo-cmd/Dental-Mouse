package com.dentalmouse.backend.dto;

import com.dentalmouse.backend.model.HistorialClinico;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record HistorialResponse(
        Long id,
        Long citaId,
        Long pacienteId,
        String paciente,
        Long especialistaId,
        String especialista,
        String tratamiento,
        LocalDate fechaCita,
        String diagnostico,
        String procedimiento,
        String notas,
        LocalDateTime creadoEn
) {
    public static HistorialResponse de(HistorialClinico h) {
        var cita = h.getCita();
        var esp = cita.getHorario().getEspecialista();
        return new HistorialResponse(
                h.getId(),
                cita.getId(),
                cita.getPaciente().getId(),
                cita.getPaciente().getNombre() + " " + cita.getPaciente().getApellido(),
                esp.getId(),
                esp.getUsuario().getNombre() + " " + esp.getUsuario().getApellido(),
                cita.getTratamiento().getNombre(),
                cita.getHorario().getFecha(),
                h.getDiagnostico(),
                h.getProcedimiento(),
                h.getNotas(),
                h.getCreadoEn());
    }
}