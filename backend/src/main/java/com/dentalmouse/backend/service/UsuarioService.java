package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.UsuarioRequest;
import com.dentalmouse.backend.dto.UsuarioResponse;
import com.dentalmouse.backend.model.Usuario;
import com.dentalmouse.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public List<UsuarioResponse> listar() {
        return repository.findAll().stream().map(UsuarioResponse::de).toList();
    }

    public UsuarioResponse crear(UsuarioRequest r) {
        if (repository.existsByEmail(r.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El email ya está registrado");
        }
        Usuario u = new Usuario();
        u.setNombre(r.nombre());
        u.setApellido(r.apellido());
        u.setEmail(r.email());
        u.setPasswordHash(passwordEncoder.encode(r.password()));
        u.setTelefono(r.telefono());
        u.setRol(r.rol());
        return UsuarioResponse.de(repository.save(u));
    }
}