package com.migugalma.tiendacocina.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // (1) Crear un producto nuevo -> 201 Created
    @PostMapping
    public ResponseEntity<Producto> ingresar(@RequestBody Producto producto) {
        Producto nuevo = productoService.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // (2) Listar todos los productos -> 200 OK
    @GetMapping
    public ResponseEntity<List<Producto>> listarTodos() {
        return ResponseEntity.ok(productoService.listarTodos());
    }

    // (3) Buscar un producto por id -> 200 OK
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscarPorId(@PathVariable("id") int idProducto) {
        return ResponseEntity.ok(productoService.obtenerPorId(idProducto));
    }

    // (4) Modificar un producto por id -> 200 OK
    @PutMapping("/{id}")
    public ResponseEntity<Producto> modificar(@PathVariable("id") int idProducto, @RequestBody Producto datos) {
        return ResponseEntity.ok(productoService.modificar(idProducto, datos));
    }

    // (5) Eliminar un producto por id -> 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") int idProducto) {
        productoService.eliminar(idProducto);
        return ResponseEntity.noContent().build();
    }
}