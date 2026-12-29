package com.dentalmouse.backend.dto;

import com.dentalmouse.backend.model.Tratamiento;

public record TratamientoResponse(Long id, String nombre, Integer duracionMin, String descripcion) {

    public static TratamientoResponse de(Tratamiento t) {
        return new TratamientoResponse(t.getId(), t.getNombre(), t.getDuracionMin(), t.getDescripcion());
    }
}