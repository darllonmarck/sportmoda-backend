package com.sportmoda.inventario.repository;

import com.sportmoda.inventario.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Acceso a datos de Categoria. Spring Data JPA crea la implementación
 * y aporta findAll, findById, save, delete, etc.
 */
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    /** Busca categorías cuyo nombre contenga el texto, sin distinguir mayúsculas. */
    List<Categoria> findByNombreContainingIgnoreCase(String texto);

    /** Comprueba si ya existe una categoría con ese nombre. */
    boolean existsByNombreIgnoreCase(String nombre);

    /** Igual que el anterior, pero ignorando la categoría que se está actualizando. */
    boolean existsByNombreIgnoreCaseAndIdCategoriaNot(String nombre, Integer idCategoria);
}
