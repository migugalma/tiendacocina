package com.migugalma.tiendacocina.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.repository.ProductoRepository;
import com.migugalma.tiendacocina.util.Validador;

@Service
@Transactional(readOnly = true)
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    // (1) POST de nuevo producto
    @Transactional
    public Producto guardar(Producto pto) {
        Validador.validarCategoria(pto.getIdCategoria());
        Validador.validarNombre(pto.getNombre());
        Validador.validarMarca(pto.getMarca());
        Validador.validarPrecio(pto.getPrecio());
        Validador.validarCosto(pto.getCosto());
        Validador.validarStock(pto.getStock());

        pto.setIdProducto(0);
        return repository.save(pto);
    }

    // (2) GET de todos los productos
    public List<Producto> listarTodos() {
        return repository.findAll();
    }

    // (3) GET por id
    public Producto obtenerPorId(int idProducto) {
        return repository.findById(idProducto)
                .orElseThrow(() -> new NoSuchElementException("Producto no encontrado con id: " + idProducto));
    }

    // (4) PUT por id
    @Transactional
    public Producto modificar(int idProducto, Producto datos) {
        Producto pto = obtenerPorId(idProducto);

        Validador.validarCategoria(datos.getIdCategoria());
        Validador.validarNombre(datos.getNombre());
        Validador.validarMarca(datos.getMarca());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarCosto(datos.getCosto());
        Validador.validarStock(datos.getStock());

        pto.setIdCategoria(datos.getIdCategoria());
        pto.setNombre(datos.getNombre());
        pto.setMarca(datos.getMarca());
        pto.setPrecio(datos.getPrecio());
        pto.setCosto(datos.getCosto());
        pto.setStock(datos.getStock());

        return repository.save(pto);
    }

    // (5) DELETE por id
    @Transactional
    public void eliminar(int idProducto) {
        Producto pto = obtenerPorId(idProducto);
        repository.delete(pto);
    }
}