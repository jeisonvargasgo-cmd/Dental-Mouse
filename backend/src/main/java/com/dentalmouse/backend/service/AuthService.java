package com.dentalmouse.backend.service;

import com.dentalmouse.backend.dto.AuthResponse;
import com.dentalmouse.backend.dto.LoginRequest;
import com.dentalmouse.backend.dto.RegistroRequest;
import com.dentalmouse.backend.exception.ConflictoException;
import com.dentalmouse.backend.exception.CredencialesInvalidasException;
import com.dentalmouse.backend.model.Especialista;
import com.dentalmouse.backend.model.Rol;
import com.dentalmouse.backend.model.Usuario;
import com.dentalmouse.backend.repository.EspecialistaRepository;
import com.dentalmouse.backend.repository.UsuarioRepository;
import com.dentalmouse.backend.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final EspecialistaRepository especialistaRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest r) {
        Usuario usuario = usuarioRepository.findByEmail(r.email())
                .orElseThrow(CredencialesInvalidasException::new);
        if (!passwordEncoder.matches(r.password(), usuario.getPasswordHash())) {
            throw new CredencialesInvalidasException();
        }
        return respuesta(usuario);
    }

    @Transactional
    public AuthResponse registrar(RegistroRequest r) {
        if (usuarioRepository.existsByEmail(r.email())) {
            throw new ConflictoException("Ya existe un usuario con ese email");
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(r.nombre());
        usuario.setApellido(r.apellido());
        usuario.setEmail(r.email());
        usuario.setTelefono(r.telefono());
        usuario.setPasswordHash(passwordEncoder.encode(r.password()));
        usuario.setRol(Rol.PACIENTE);
        return respuesta(usuarioRepository.save(usuario));
    }

    private AuthResponse respuesta(Usuario u) {
        Long especialistaId = especialistaRepository.findByUsuarioId(u.getId())
                .map(Especialista::getId)
                .orElse(null);
        return new AuthResponse(jwtService.generar(u), "Bearer", jwtService.getExpiracionMinutos(),
                u.getId(), u.getNombre(), u.getApellido(), u.getEmail(), u.getRol(), especialistaId);
    }
}