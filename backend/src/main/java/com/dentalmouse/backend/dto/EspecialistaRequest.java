package com.dentalmouse.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record EspecialistaRequest(
        @NotNull Long usuarioId,
        @NotBlank @Size(max = 100) String especialidad
) {}