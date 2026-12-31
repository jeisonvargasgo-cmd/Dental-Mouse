package com.dentalmouse.backend.dto;

import com.dentalmouse.backend.model.Rol;

public record AuthResponse(
        String token,
        String tipo,
        long expiraEnMinutos,
        Long id,
        String nombre,
        String apellido,
        String email,
        Rol rol,
        Long especialistaId
) {}