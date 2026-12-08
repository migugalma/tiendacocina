package com.migugalma.tiendacocina.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.migugalma.tiendacocina.dto.CompraRequest;
import com.migugalma.tiendacocina.model.Compra;
import com.migugalma.tiendacocina.model.LineaCompra;
import com.migugalma.tiendacocina.service.CompraService;

@RestController
@RequestMapping("/compras")
public class CompraController {

    private final CompraService compraService;

    public CompraController(CompraService compraService) {
        this.compraService = compraService;
    }

    // (1) Registra una compra y la lista de sus productos
    @PostMapping
    public ResponseEntity<Compra> crear(@RequestBody CompraRequest request) {
        Compra creada = compraService.registrarCompra(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // (2) Lista todas las compras
    @GetMapping
    public ResponseEntity<List<Compra>> listar() {
        return ResponseEntity.ok(compraService.listarTodas());
    }

    // (3) Busca una compra por id
    @GetMapping("/{id}")
    public ResponseEntity<Compra> obtenerPorId(@PathVariable int id) {
        return ResponseEntity.ok(compraService.obtenerPorId(id));
    }

    // (4) Busca el detalle (líneas) de una compra
    @GetMapping("/{id}/lineas")
    public ResponseEntity<List<LineaCompra>> obtenerLineas(@PathVariable int id) {
        return ResponseEntity.ok(compraService.obtenerLineasPorCompra(id));
    }
}