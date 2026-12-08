package com.sportmoda.inventario.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Convierte las excepciones en respuestas JSON claras, con el código HTTP adecuado.
 */
@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    /** Datos que no cumplen las validaciones (@NotBlank, @Size, @Min...). */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespuestaError> manejarValidacion(MethodArgumentNotValidException error,
                                                            HttpServletRequest solicitud) {
        List<String> detalles = error.getBindingResult().getFieldErrors().stream()
                .map(campo -> campo.getField() + ": " + campo.getDefaultMessage())
                .sorted()
                .toList();
        return construir(HttpStatus.BAD_REQUEST, "Los datos enviados no son válidos.", detalles, solicitud);
    }

    /** JSON mal formado o con un tipo de dato incorrecto (por ejemplo, texto en un número). */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<RespuestaError> manejarJsonInvalido(HttpMessageNotReadableException error,
                                                              HttpServletRequest solicitud) {
        return construir(HttpStatus.BAD_REQUEST,
                "El cuerpo de la solicitud no es un JSON válido o tiene un tipo de dato incorrecto.",
                List.of(), solicitud);
    }

    /** Parámetro de la ruta con formato inválido (por ejemplo, /api/categorias/abc). */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<RespuestaError> manejarTipoParametro(MethodArgumentTypeMismatchException error,
                                                               HttpServletRequest solicitud) {
        return construir(HttpStatus.BAD_REQUEST,
                "El parámetro '" + error.getName() + "' tiene un formato inválido.",
                List.of(), solicitud);
    }

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<RespuestaError> manejarNoEncontrado(RecursoNoEncontradoException error,
                                                              HttpServletRequest solicitud) {
        return construir(HttpStatus.NOT_FOUND, error.getMessage(), List.of(), solicitud);
    }

    @ExceptionHandler(ReglaNegocioException.class)
    public ResponseEntity<RespuestaError> manejarReglaNegocio(ReglaNegocioException error,
                                                              HttpServletRequest solicitud) {
        return construir(error.getEstadoHttp(), error.getMessage(), List.of(), solicitud);
    }

    /** Restricciones de la base de datos (duplicados, llaves foráneas). */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<RespuestaError> manejarIntegridad(DataIntegrityViolationException error,
                                                            HttpServletRequest solicitud) {
        return construir(HttpStatus.CONFLICT,
                "La operación viola una restricción de la base de datos (dato duplicado o registro con dependencias).",
                List.of(), solicitud);
    }

    private ResponseEntity<RespuestaError> construir(HttpStatus estado, String mensaje,
                                                     List<String> detalles, HttpServletRequest solicitud) {
        RespuestaError cuerpo = new RespuestaError(LocalDateTime.now(), estado.value(),
                estado.getReasonPhrase(), mensaje, detalles, solicitud.getRequestURI());
        return ResponseEntity.status(estado).body(cuerpo);
    }
}
