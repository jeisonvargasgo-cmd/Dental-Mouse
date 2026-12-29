package com.dentalmouse.backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TratamientoRequest(
        @NotBlank @Size(max = 100) String nombre,
        @NotNull @Min(10) @Max(480) Integer duracionMin,
        @Size(max = 500) String descripcion
) {}