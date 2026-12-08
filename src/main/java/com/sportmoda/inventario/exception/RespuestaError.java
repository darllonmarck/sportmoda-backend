package com.sportmoda.inventario.exception;

import java.time.LocalDateTime;
import java.util.List;

/** Cuerpo JSON que devuelve la API cuando ocurre un error. */
public record RespuestaError(
        LocalDateTime fecha,
        int estado,
        String error,
        String mensaje,
        List<String> detalles,
        String ruta) {
}
