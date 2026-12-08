package com.sportmoda.inventario.service;

import com.sportmoda.inventario.dto.CategoriaDTO;
import com.sportmoda.inventario.exception.RecursoNoEncontradoException;
import com.sportmoda.inventario.exception.ReglaNegocioException;
import com.sportmoda.inventario.model.Categoria;
import com.sportmoda.inventario.repository.CategoriaRepository;
import com.sportmoda.inventario.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implementa las reglas del negocio de las categorías y delega el acceso a datos al Repository.
 */
@Service
@Transactional(readOnly = true)
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository, ProductoRepository productoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Categoria> listar(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return categoriaRepository.findAll();
        }
        return categoriaRepository.findByNombreContainingIgnoreCase(nombre.trim());
    }

    @Override
    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id).orElseThrow(
                () -> new RecursoNoEncontradoException("No existe una categoría con id " + id + "."));
    }

    @Override
    @Transactional
    public Categoria crear(CategoriaDTO datos) {
        String nombre = datos.nombre().trim();
        if (categoriaRepository.existsByNombreIgnoreCase(nombre)) {
            throw new ReglaNegocioException("Ya existe una categoría con el nombre '" + nombre + "'.",
                    HttpStatus.CONFLICT);
        }
        Categoria categoria = new Categoria(nombre, datos.descripcion(), datos.estado());
        return categoriaRepository.saveAndFlush(categoria);
    }

    @Override
    @Transactional
    public Categoria actualizar(Integer id, CategoriaDTO datos) {
        Categoria categoria = buscarPorId(id);
        String nombre = datos.nombre().trim();
        if (categoriaRepository.existsByNombreIgnoreCaseAndIdCategoriaNot(nombre, id)) {
            throw new ReglaNegocioException("Ya existe otra categoría con el nombre '" + nombre + "'.",
                    HttpStatus.CONFLICT);
        }
        categoria.setNombre(nombre);
        categoria.setDescripcion(datos.descripcion());
        categoria.setEstado(datos.estado());
        return categoriaRepository.saveAndFlush(categoria);
    }

    @Override
    @Transactional
    public void eliminar(Integer id) {
        Categoria categoria = buscarPorId(id);
        if (productoRepository.existsByCategoriaIdCategoria(id)) {
            throw new ReglaNegocioException("No se puede eliminar la categoría: tiene productos asociados.",
                    HttpStatus.CONFLICT);
        }
        categoriaRepository.delete(categoria);
        categoriaRepository.flush();
    }
}
