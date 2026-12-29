package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.EspecialistaRequest;
import com.dentalmouse.backend.dto.EspecialistaResponse;
import com.dentalmouse.backend.dto.EspecialistaUpdateRequest;
import com.dentalmouse.backend.exception.ConflictoException;
import com.dentalmouse.backend.exception.RecursoNoEncontradoException;
import com.dentalmouse.backend.model.Especialista;
import com.dentalmouse.backend.model.Rol;
import com.dentalmouse.backend.model.Usuario;
import com.dentalmouse.backend.repository.EspecialistaRepository;
import com.dentalmouse.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EspecialistaService {

    private final EspecialistaRepository repository;
    private final UsuarioRepository usuarioRepository;

    public List<EspecialistaResponse> listar() {
        return repository.findAll().stream().map(EspecialistaResponse::de).toList();
    }

    public EspecialistaResponse buscar(Long id) {
        return EspecialistaResponse.de(obtener(id));
    }

    public EspecialistaResponse crear(EspecialistaRequest r) {
        Usuario usuario = usuarioRepository.findById(r.usuarioId())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Usuario no encontrado con id " + r.usuarioId()));

        if (usuario.getRol() != Rol.ESPECIALISTA) {
            throw new ConflictoException("El usuario no tiene el rol ESPECIALISTA");
        }
        if (repository.existsByUsuarioId(usuario.getId())) {
            throw new ConflictoException("Ese usuario ya está registrado como especialista");
        }

        Especialista e = new Especialista();
        e.setUsuario(usuario);
        e.setEspecialidad(r.especialidad());
        return EspecialistaResponse.de(repository.save(e));
    }

    public EspecialistaResponse actualizar(Long id, EspecialistaUpdateRequest r) {
        Especialista e = obtener(id);
        e.setEspecialidad(r.especialidad());
        return EspecialistaResponse.de(repository.save(e));
    }

    public void eliminar(Long id) {
        repository.delete(obtener(id));
    }

    private Especialista obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "Especialista no encontrado con id " + id));
    }
}