package com.dentalmouse.backend.controller;

import com.dentalmouse.backend.dto.EspecialistaRequest;
import com.dentalmouse.backend.dto.EspecialistaResponse;
import com.dentalmouse.backend.dto.EspecialistaUpdateRequest;
import com.dentalmouse.backend.service.EspecialistaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialistas")
@RequiredArgsConstructor
public class EspecialistaController {

    private final EspecialistaService service;

    @GetMapping
    public List<EspecialistaResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public EspecialistaResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<EspecialistaResponse> crear(@Valid @RequestBody EspecialistaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PutMapping("/{id}")
    public EspecialistaResponse actualizar(@PathVariable Long id,
                                           @Valid @RequestBody EspecialistaUpdateRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}