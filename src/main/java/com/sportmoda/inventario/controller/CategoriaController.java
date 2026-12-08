package com.sportmoda.inventario.controller;

import com.sportmoda.inventario.dto.CategoriaDTO;
import com.sportmoda.inventario.model.Categoria;
import com.sportmoda.inventario.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoints REST del módulo de Categorías.
 * Ruta base: /api/categorias
 */
@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    /** GET /api/categorias  (opcional: ?nombre=texto) */
    @GetMapping
    public ResponseEntity<List<Categoria>> listar(@RequestParam(required = false) String nombre) {
        return ResponseEntity.ok(categoriaService.listar(nombre));
    }

    /** GET /api/categorias/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<Categoria> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(categoriaService.buscarPorId(id));
    }

    /** POST /api/categorias  -> 201 Created */
    @PostMapping
    public ResponseEntity<Categoria> crear(@Valid @RequestBody CategoriaDTO datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaService.crear(datos));
    }

    /** PUT /api/categorias/{id} */
    @PutMapping("/{id}")
    public ResponseEntity<Categoria> actualizar(@PathVariable Integer id,
                                                @Valid @RequestBody CategoriaDTO datos) {
        return ResponseEntity.ok(categoriaService.actualizar(id, datos));
    }

    /** DELETE /api/categorias/{id}  -> 204 No Content */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        categoriaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
