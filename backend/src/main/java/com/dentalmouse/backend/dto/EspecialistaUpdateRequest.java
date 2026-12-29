package com.dentalmouse.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record EspecialistaUpdateRequest(
        @NotBlank @Size(max = 100) String especialidad
) {}