package com.sportmoda.inventario.repository;

import com.sportmoda.inventario.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Acceso a datos de Producto.
 */
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByNombreContainingIgnoreCase(String texto);

    /** Productos de una categoría (recorre la relación categoria.idCategoria). */
    List<Producto> findByCategoriaIdCategoria(Integer idCategoria);

    boolean existsByCategoriaIdCategoria(Integer idCategoria);

    boolean existsByCodigoIgnoreCase(String codigo);

    boolean existsByCodigoIgnoreCaseAndIdProductoNot(String codigo, Integer idProducto);

    /** Productos activos cuyo stock es menor o igual al mínimo. */
    @Query("SELECT p FROM Producto p WHERE p.stockActual <= p.stockMinimo AND p.estado = true ORDER BY p.idProducto")
    List<Producto> buscarConStockBajo();
}
