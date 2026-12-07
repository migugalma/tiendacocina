package com.migugalma.tiendacocina.controller.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// import com.migugalma.tiendacocina.dto.ProductoRequestDTO;
// import com.migugalma.tiendacocina.dto.ProductoResponseDTO;
import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.service.ProductoService;

@RestController
@RequestMapping("/producto")
public class ProductoController {
     
    private final ProductoService productoService;

    @Autowired
    public ProductoController (ProductoService productoService) {
        this.productoService = productoService;
    }

    // (1) Crear un producto nuevo

    @PostMapping
    public ResponseEntity<Producto> ingresar (@RequestBody Producto producto) {
        Producto nuevo = productoService.guardar(producto);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo);
    }

    // (2) Listar todos los productos del catalogo

    @GetMapping
    public ResponseEntity<List<Producto>> listarTodos() {
        return ResponseEntity.ok(ProductoService.listarTodos());
    }  

    // (3) Buscar un solo producto por id
    @GetMapping("/{id}")
    public ResponseEntity<Producto> buscarPorId(@PathVariable int idProducto ) {
        return ResponseEntity.ok(ProductoService.buscarPorId(idProducto)); 
    }

    // (4) Modificar datos del producto por id
    @PutMapping("/{id}")
    public ResponseEntity<Producto> modificar(@PathVariable int idProducto, @RequestBody Producto datos) {
        return ResponseEntity.ok (productoService.modificar(idProducto, datos));       
    } 

    // (5) Eliminar el producto por id

    @DeleteMapping ("/{id}")
    public ResponseEntity<Producto> eliminar(@PathVariable int idProducto) {
        return ResponseEntity.noContent().build();
    }
}


