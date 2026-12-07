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

import com.migugalma.tiendacocina.dto.VentaRequest;
import com.migugalma.tiendacocina.model.LineaVenta;
import com.migugalma.tiendacocina.model.Venta;
import com.migugalma.tiendacocina.service.VentaService;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    // POST /ventas -> registra una venta y sus líneas (201 Created)
    @PostMapping
    public ResponseEntity<Venta> crear(@RequestBody VentaRequest request) {
        Venta creada = ventaService.registrarVenta(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // GET /ventas -> lista todas las ventas (200 OK)
    @GetMapping
    public ResponseEntity<List<Venta>> listar() {
        return ResponseEntity.ok(ventaService.listarTodas());
    }

    // GET /ventas/{id} -> obtiene una venta por ID (200 OK)
    @GetMapping("/{id}")
    public ResponseEntity<Venta> obtenerPorId(@PathVariable int id) {
        return ResponseEntity.ok(ventaService.obtenerPorId(id));
    }

    // GET /ventas/{id}/lineas -> obtiene el detalle de productos de una venta (200 OK)
    @GetMapping("/{id}/lineas")
    public ResponseEntity<List<LineaVenta>> obtenerLineas(@PathVariable int id) {
        return ResponseEntity.ok(ventaService.obtenerLineasPorVenta(id));
    }
}
