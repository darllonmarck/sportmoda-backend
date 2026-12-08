package com.sportmoda.inventario.controller;

import com.sportmoda.inventario.dto.ProductoDTO;
import com.sportmoda.inventario.model.Producto;
import com.sportmoda.inventario.service.ProductoService;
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
 * Endpoints REST del módulo de Productos.
 * Ruta base: /api/productos
 */
@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    /** GET /api/productos  (opcional: ?nombre=texto) */
    @GetMapping
    public ResponseEntity<List<Producto>> listar(@RequestParam(required = false) String nombre) {
        return ResponseEntity.ok(productoService.listar(nombre));
    }

    /** GET /api/productos/stock-bajo */
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<Producto>> listarStockBajo() {
        return ResponseEntity.ok(productoService.listarStockBajo());
    }

    /** GET /api/productos/categoria/{idCategoria} */
    @GetMapping("/categoria/{idCategoria}")
    public ResponseEntity<List<Producto>> listarPorCategoria(@PathVariable Integer idCategoria) {
        return ResponseEntity.ok(productoService.listarPorCategoria(idCategoria));
    }

    /** GET /api/productos/{id} */
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(productoService.buscarPorId(id));
    }

    /** POST /api/productos  -> 201 Created */
    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody ProductoDTO datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.crear(datos));
    }

    /** PUT /api/productos/{id} */
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Integer id,
                                               @Valid @RequestBody ProductoDTO datos) {
        return ResponseEntity.ok(productoService.actualizar(id, datos));
    }

    /** DELETE /api/productos/{id}  -> 204 No Content */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
