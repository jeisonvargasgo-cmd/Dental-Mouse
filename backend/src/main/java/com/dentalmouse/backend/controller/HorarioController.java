package com.dentalmouse.backend.controller;

import com.dentalmouse.backend.dto.HorarioGenerarRequest;
import com.dentalmouse.backend.dto.HorarioRequest;
import com.dentalmouse.backend.dto.HorarioResponse;
import com.dentalmouse.backend.model.EstadoHorario;
import com.dentalmouse.backend.service.HorarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/horarios")
@RequiredArgsConstructor
public class HorarioController {

    private final HorarioService service;

    @GetMapping
    public List<HorarioResponse> listar(
            @RequestParam(required = false) Long especialistaId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha,
            @RequestParam(required = false) EstadoHorario estado) {
        return service.listar(especialistaId, fecha, estado);
    }

    @GetMapping("/{id}")
    public HorarioResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<HorarioResponse> crear(@Valid @RequestBody HorarioRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PostMapping("/generar")
    public ResponseEntity<List<HorarioResponse>> generar(
            @Valid @RequestBody HorarioGenerarRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.generar(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}