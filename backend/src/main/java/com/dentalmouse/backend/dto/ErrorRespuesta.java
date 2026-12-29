package com.dentalmouse.backend.dto;

import java.util.Map;

public record ErrorRespuesta(int status, String mensaje, Map<String, String> errores) {

    public static ErrorRespuesta de(int status, String mensaje) {
        return new ErrorRespuesta(status, mensaje, null);
    }
}