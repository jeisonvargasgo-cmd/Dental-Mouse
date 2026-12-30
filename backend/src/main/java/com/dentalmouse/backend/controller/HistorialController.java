package com.dentalmouse.backend.controller;

import com.dentalmouse.backend.dto.HistorialRequest;
import com.dentalmouse.backend.dto.HistorialResponse;
import com.dentalmouse.backend.dto.HistorialUpdateRequest;
import com.dentalmouse.backend.service.HistorialService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historiales")
@RequiredArgsConstructor
public class HistorialController {

    private final HistorialService service;

    @GetMapping
    public List<HistorialResponse> listar(@RequestParam(required = false) Long pacienteId) {
        return service.listar(pacienteId);
    }

    @GetMapping("/{id}")
    public HistorialResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<HistorialResponse> crear(@Valid @RequestBody HistorialRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PutMapping("/{id}")
    public HistorialResponse actualizar(@PathVariable Long id,
                                        @Valid @RequestBody HistorialUpdateRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}