package com.sportmoda.inventario.exception;

import org.springframework.http.HttpStatus;

/** Se lanza cuando una operación incumple una regla del negocio (duplicados, dependencias...). */
public class ReglaNegocioException extends RuntimeException {

    private final HttpStatus estadoHttp;

    public ReglaNegocioException(String mensaje, HttpStatus estadoHttp) {
        super(mensaje);
        this.estadoHttp = estadoHttp;
    }

    public HttpStatus getEstadoHttp() {
        return estadoHttp;
    }
}
