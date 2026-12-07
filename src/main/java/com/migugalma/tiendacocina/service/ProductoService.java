package com.migugalma.tiendacocina.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

//import com.migugalma.tiendacocina.dto.ProductoConCategoria;
//import com.migugalma.tiendacocina.exception.ProductoDuplicadoException;
//import com.migugalma.tiendacocina.exception.ProductoNoEncontradoException;
import com.migugalma.tiendacocina.model.Categoria;
import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.repository.CategoriaRepository;
import com.migugalma.tiendacocina.repository.ProductoRepository;
//import com.migugalma.tiendacocina.util.Validador;
import com.migugalma.tiendacocina.util.Validador;

@Service
public class ProductoService{

    private final ProductoRepository repository;

    @Autowired
    public ProductoService (ProductoRepository repository) {
        this.repository = repository;
    }

    // (1) POST de nuevo producto
    public Producto guardar(Producto pto){
     
        //Se completa validando los datos
        Validador.validarCategoria(pto.getIdCategoria);
        Validador.validarNombre(pto.getNombre);
        Validador.validarMarca(pto.getMarca);
        Validador.validarPrecio(pto.getPrecio);
        Validador.validarCosto(pto.getCosto);
        Validador.validarStock(pto.getStock);

        return repository.save(pto);
    }

    // (2) GET de todos los productos

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    // (3) GET por id

    public Producto obtenerPorId(int IdProducto) {
        return productoRepository.findById(IdProducto);
    }

    // (4) PUT por id

    public Producto modificar(int idProducto, Producto datos) {
        Producto pto = obtenerPorId(idProducto);
        
        Validador.validarCategoria(datos.getIdCategoria);
        Validador.validarNombre(datos.getNombre);
        Validador.validarMarca(datos.getMarca);
        Validador.validarPrecio(datos.getPrecio);
        Validador.validarCosto(datos.getCosto);
        Validador.validarStock(datos.getStock);

        // Ahora se realiza el completado del campo
        
        pto.setIdCategoria(datos.getIdCategoria);
        pto.setNombre(datos.getNombre);
        pto.setMarca(datos.getMarca);
        pto.setPrecio(datos.getPrecio);
        pto.setCosto(datos.getCosto);
        pto.setStock(datos.getStock);

        return repository.save(pto);
    }

    public void eliminar (int idProducto) {
        Producto pto = obtenerPorId(idProducto);
        repository.delete(pto);
    }

}
