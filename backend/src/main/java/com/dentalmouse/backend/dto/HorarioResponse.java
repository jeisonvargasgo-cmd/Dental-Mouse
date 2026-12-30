package com.dentalmouse.backend.dto;

import com.dentalmouse.backend.model.EstadoHorario;
import com.dentalmouse.backend.model.Horario;

import java.time.LocalDate;
import java.time.LocalTime;

public record HorarioResponse(
        Long id,
        Long especialistaId,
        String especialista,
        LocalDate fecha,
        LocalTime horaInicio,
        LocalTime horaFin,
        EstadoHorario estado
) {
    public static HorarioResponse de(Horario h) {
        String nombre = h.getEspecialista().getUsuario().getNombre()
                + " " + h.getEspecialista().getUsuario().getApellido();
        return new HorarioResponse(h.getId(), h.getEspecialista().getId(), nombre,
                h.getFecha(), h.getHoraInicio(), h.getHoraFin(), h.getEstado());
    }
}
