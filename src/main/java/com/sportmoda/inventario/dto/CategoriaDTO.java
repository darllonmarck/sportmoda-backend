package com.sportmoda.inventario.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/**
 * Datos que el cliente envía para crear o actualizar una categoría.
 * Aquí se definen las validaciones de entrada.
 */
public record CategoriaDTO(

        @NotBlank(message = "El nombre de la categoría es obligatorio.")
        @Size(max = 100, message = "El nombre admite máximo 100 caracteres.")
        @Pattern(regexp = "^[\\p{L}0-9 .&-]*$",
                message = "El nombre solo admite letras, números, espacios, punto, guion y &.")
        String nombre,

        @Size(max = 255, message = "La descripción admite máximo 255 caracteres.")
        String descripcion,

        @NotNull(message = "Debe indicar si la categoría está activa (true o false).")
        Boolean estado) {
}
