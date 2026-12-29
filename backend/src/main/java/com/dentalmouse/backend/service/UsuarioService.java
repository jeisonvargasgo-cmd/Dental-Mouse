package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.UsuarioRequest;
import com.dentalmouse.backend.dto.UsuarioResponse;
import com.dentalmouse.backend.dto.UsuarioUpdateRequest;
import com.dentalmouse.backend.exception.ConflictoException;
import com.dentalmouse.backend.exception.RecursoNoEncontradoException;
import com.dentalmouse.backend.model.Usuario;
import com.dentalmouse.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    public List<UsuarioResponse> listar() {
        return repository.findAll().stream().map(UsuarioResponse::de).toList();
    }

    public UsuarioResponse buscar(Long id) {
        return UsuarioResponse.de(obtener(id));
    }

    public UsuarioResponse crear(UsuarioRequest r) {
        if (repository.existsByEmail(r.email())) {
            throw new ConflictoException("El email ya está registrado");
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

    public UsuarioResponse actualizar(Long id, UsuarioUpdateRequest r) {
        Usuario u = obtener(id);
        if (repository.existsByEmailAndIdNot(r.email(), id)) {
            throw new ConflictoException("El email ya está registrado por otro usuario");
        }
        u.setNombre(r.nombre());
        u.setApellido(r.apellido());
        u.setEmail(r.email());
        u.setTelefono(r.telefono());
        u.setRol(r.rol());
        return UsuarioResponse.de(repository.save(u));
    }

    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    private Usuario obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id " + id));
    }
}