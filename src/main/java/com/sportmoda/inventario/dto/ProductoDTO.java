package com.sportmoda.inventario.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

/**
 * Datos que el cliente envía para crear o actualizar un producto.
 * La categoría se indica con su identificador (idCategoria).
 */
public record ProductoDTO(

        @NotBlank(message = "El código del producto es obligatorio.")
        @Size(max = 30, message = "El código admite máximo 30 caracteres.")
        @Pattern(regexp = "^[A-Za-z0-9-]*$",
                message = "El código solo admite letras, números y guion.")
        String codigo,

        @NotBlank(message = "El nombre del producto es obligatorio.")
        @Size(max = 150, message = "El nombre admite máximo 150 caracteres.")
        String nombre,

        @Size(max = 10, message = "La talla admite máximo 10 caracteres.")
        String talla,

        @Size(max = 40, message = "El color admite máximo 40 caracteres.")
        String color,

        @NotNull(message = "El precio de venta es obligatorio.")
        @DecimalMin(value = "0.0", message = "El precio de venta no puede ser negativo.")
        @Digits(integer = 10, fraction = 2, message = "El precio admite hasta 10 enteros y 2 decimales.")
        BigDecimal precioVenta,

        @NotNull(message = "El stock actual es obligatorio.")
        @Min(value = 0, message = "El stock actual no puede ser negativo.")
        Integer stockActual,

        @NotNull(message = "El stock mínimo es obligatorio.")
        @Min(value = 0, message = "El stock mínimo no puede ser negativo.")
        Integer stockMinimo,

        @NotNull(message = "Debe indicar la categoría del producto (idCategoria).")
        Integer idCategoria,

        /** Opcional: si no se envía, el producto queda activo. */
        Boolean estado) {
}
