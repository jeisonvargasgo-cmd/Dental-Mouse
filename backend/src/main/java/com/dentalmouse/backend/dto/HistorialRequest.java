package com.dentalmouse.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record HistorialRequest(
        @NotNull Long citaId,
        @NotBlank @Size(max = 1000) String diagnostico,
        @Size(max = 1000) String procedimiento,
        @Size(max = 2000) String notas
) {}