package com.dentalmouse.backend.controller;

import com.dentalmouse.backend.dto.TratamientoRequest;
import com.dentalmouse.backend.dto.TratamientoResponse;
import com.dentalmouse.backend.service.TratamientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tratamientos")
@RequiredArgsConstructor
public class TratamientoController {

    private final TratamientoService service;

    @GetMapping
    public List<TratamientoResponse> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public TratamientoResponse buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public ResponseEntity<TratamientoResponse> crear(@Valid @RequestBody TratamientoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(request));
    }

    @PutMapping("/{id}")
    public TratamientoResponse actualizar(@PathVariable Long id,
                                          @Valid @RequestBody TratamientoRequest request) {
        return service.actualizar(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}