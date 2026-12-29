package com.dentalmouse.backend.dto;

import com.dentalmouse.backend.model.Especialista;

public record EspecialistaResponse(
        Long id,
        Long usuarioId,
        String nombre,
        String apellido,
        String email,
        String especialidad
) {
    public static EspecialistaResponse de(Especialista e) {
        return new EspecialistaResponse(
                e.getId(),
                e.getUsuario().getId(),
                e.getUsuario().getNombre(),
                e.getUsuario().getApellido(),
                e.getUsuario().getEmail(),
                e.getEspecialidad());
    }
}