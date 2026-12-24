package com.dentalmouse.backend.dto;

import com.dentalmouse.backend.model.Rol;
import com.dentalmouse.backend.model.Usuario;

public record UsuarioResponse(
        Long id,
        String nombre,
        String apellido,
        String email,
        String telefono,
        Rol rol
) {
    public static UsuarioResponse de(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getNombre(), u.getApellido(),
                u.getEmail(), u.getTelefono(), u.getRol());
    }
}