package com.dentalmouse.backend.dto;

import com.dentalmouse.backend.model.Cita;
import com.dentalmouse.backend.model.EstadoCita;

import java.time.LocalDate;
import java.time.LocalTime;

public record CitaResponse(
        Long id,
        Long pacienteId,
        String paciente,
        Long horarioId,
        Long especialistaId,
        String especialista,
        Long tratamientoId,
        String tratamiento,
        LocalDate fecha,
        LocalTime horaInicio,
        LocalTime horaFin,
        EstadoCita estado,
        String motivo
) {
    public static CitaResponse de(Cita c) {
        var esp = c.getHorario().getEspecialista();
        return new CitaResponse(
                c.getId(),
                c.getPaciente().getId(),
                c.getPaciente().getNombre() + " " + c.getPaciente().getApellido(),
                c.getHorario().getId(),
                esp.getId(),
                esp.getUsuario().getNombre() + " " + esp.getUsuario().getApellido(),
                c.getTratamiento().getId(),
                c.getTratamiento().getNombre(),
                c.getHorario().getFecha(),
                c.getHorario().getHoraInicio(),
                c.getHorario().getHoraFin(),
                c.getEstado(),
                c.getMotivo());
    }
}