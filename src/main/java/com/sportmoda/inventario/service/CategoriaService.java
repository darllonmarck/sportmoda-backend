package com.sportmoda.inventario.service;

import com.sportmoda.inventario.dto.CategoriaDTO;
import com.sportmoda.inventario.model.Categoria;

import java.util.List;

/**
 * Operaciones del negocio para las categorías.
 * El Controller depende de esta interfaz y no del Repository.
 */
public interface CategoriaService {

    /** Lista las categorías; si se recibe un texto, filtra por nombre. */
    List<Categoria> listar(String nombre);

    /** Busca una categoría por su id; lanza RecursoNoEncontradoException si no existe. */
    Categoria buscarPorId(Integer id);

    Categoria crear(CategoriaDTO datos);

    Categoria actualizar(Integer id, CategoriaDTO datos);

    /** Elimina una categoría que no tenga productos asociados. */
    void eliminar(Integer id);
}
