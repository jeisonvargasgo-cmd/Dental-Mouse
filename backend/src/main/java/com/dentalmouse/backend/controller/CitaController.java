package com.dentalmouse.backend.controller;

import com.dentalmouse.backend.dto.CitaRequest;
import com.dentalmouse.backend.dto.CitaResponse;
import com.dentalmouse.backend.model.EstadoCita;
import com.dentalmouse.backend.service.CitaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@RequiredArgsConstructor
public class CitaController {

    private final CitaService service;

    @GetMapping
    public List<CitaResponse> listar(
            @RequestParam(required = false) Long pacienteId,
            @RequestParam(required = false) Long especialistaId,
            @RequestParam(required = false) EstadoCita estado) {
        return service.listar(pacienteId, especialistaId, estado);
    }

    @GetMapping("/{id}")
    public CitaResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<CitaResponse> crear(@Valid @RequestBody CitaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PatchMapping("/{id}/confirmar")
    public CitaResponse confirmar(@PathVariable Long id) {
        return service.confirmar(id);
    }

    @PatchMapping("/{id}/cancelar")
    public CitaResponse cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }

    @PatchMapping("/{id}/atender")
    public CitaResponse atender(@PathVariable Long id) {
        return service.atender(id);
    }
}
