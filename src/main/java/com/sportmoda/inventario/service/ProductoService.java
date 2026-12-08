package com.sportmoda.inventario.service;

import com.sportmoda.inventario.dto.ProductoDTO;
import com.sportmoda.inventario.model.Producto;

import java.util.List;

/**
 * Operaciones del negocio para los productos.
 */
public interface ProductoService {

    /** Lista los productos; si se recibe un texto, filtra por nombre. */
    List<Producto> listar(String nombre);

    Producto buscarPorId(Integer id);

    /** Productos activos con stock menor o igual al mínimo. */
    List<Producto> listarStockBajo();

    /** Productos de una categoría; lanza RecursoNoEncontradoException si la categoría no existe. */
    List<Producto> listarPorCategoria(Integer idCategoria);

    Producto crear(ProductoDTO datos);

    Producto actualizar(Integer id, ProductoDTO datos);

    void eliminar(Integer id);
}
