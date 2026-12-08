package com.sportmoda.inventario.service;

import com.sportmoda.inventario.dto.ProductoDTO;
import com.sportmoda.inventario.exception.RecursoNoEncontradoException;
import com.sportmoda.inventario.exception.ReglaNegocioException;
import com.sportmoda.inventario.model.Categoria;
import com.sportmoda.inventario.model.Producto;
import com.sportmoda.inventario.repository.CategoriaRepository;
import com.sportmoda.inventario.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementa las reglas del negocio de los productos.
 */
@Service
@Transactional(readOnly = true)
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Producto> listar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return productoRepository.findAll();
        }
        return productoRepository.findByNombreContainingIgnoreCase(nombre.trim());
    }

    @Override
    public Producto buscarPorId(Integer id) {
        return productoRepository.findById(id).orElseThrow(
                () -> new RecursoNoEncontradoException("No existe un producto con id " + id + "."));
    }

    @Override
    public List<Producto> listarStockBajo() {
        return productoRepository.buscarConStockBajo();
    }

    @Override
    public List<Producto> listarPorCategoria(Integer idCategoria) {
        if (!categoriaRepository.existsById(idCategoria)) {
            throw new RecursoNoEncontradoException("No existe una categoría con id " + idCategoria + ".");
        }
        return productoRepository.findByCategoriaIdCategoria(idCategoria);
    }

    @Override
    @Transactional
    public Producto crear(ProductoDTO datos) {
        String codigo = datos.codigo().trim();
        if (productoRepository.existsByCodigoIgnoreCase(codigo)) {
            throw new ReglaNegocioException("Ya existe un producto con el código '" + codigo + "'.",
                    HttpStatus.CONFLICT);
        }
        Producto producto = new Producto(codigo, datos.nombre().trim(), datos.talla(), datos.color(),
                datos.precioVenta(), datos.stockActual(), datos.stockMinimo(),
                obtenerCategoria(datos.idCategoria()),
                datos.estado() == null ? Boolean.TRUE : datos.estado());
        return productoRepository.saveAndFlush(producto);
    }

    @Override
    @Transactional
    public Producto actualizar(Integer id, ProductoDTO datos) {
        Producto producto = buscarPorId(id);
        String codigo = datos.codigo().trim();
        if (productoRepository.existsByCodigoIgnoreCaseAndIdProductoNot(codigo, id)) {
            throw new ReglaNegocioException("Ya existe otro producto con el código '" + codigo + "'.",
                    HttpStatus.CONFLICT);
        }
        producto.setCodigo(codigo);
        producto.setNombre(datos.nombre().trim());
        producto.setTalla(datos.talla());
        producto.setColor(datos.color());
        producto.setPrecioVenta(datos.precioVenta());
        producto.setStockActual(datos.stockActual());
        producto.setStockMinimo(datos.stockMinimo());
        producto.setCategoria(obtenerCategoria(datos.idCategoria()));
        if (datos.estado() != null) {
            producto.setEstado(datos.estado());
        }
        return productoRepository.saveAndFlush(producto);
    }

    @Override
    @Transactional
    public void eliminar(Integer id) {
        Producto producto = buscarPorId(id);
        productoRepository.delete(producto);
        productoRepository.flush();
    }

    /** Busca la categoría indicada; si no existe, la solicitud es inválida. */
    private Categoria obtenerCategoria(Integer idCategoria) {
        return categoriaRepository.findById(idCategoria).orElseThrow(
                () -> new ReglaNegocioException("La categoría con id " + idCategoria + " no existe.",
                        HttpStatus.BAD_REQUEST));
    }
}
