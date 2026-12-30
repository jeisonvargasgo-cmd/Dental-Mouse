package com.dentalmouse.backend.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CitaRequest(
        @NotNull Long pacienteId,
        @NotNull Long horarioId,
        @NotNull Long tratamientoId,
        @Size(max = 500) String motivo
) {}