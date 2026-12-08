package com.migugalma.tiendacocina.util;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Component;

import com.migugalma.tiendacocina.dto.CompraRequest;
import com.migugalma.tiendacocina.model.LineaCompra;
import com.migugalma.tiendacocina.model.Producto;

@Component
public class ValidadorCompra {

    public void validarSolicitud(CompraRequest request) {
        if (request == null || request.compra() == null) {
            throw new IllegalArgumentException("Los datos de la compra son obligatorios");
        }
        if (request.lineas() == null || request.lineas().isEmpty()) {
            throw new IllegalArgumentException("La compra debe tener al menos una línea de producto");
        }
    }

    public void validarLinea(LineaCompra linea) {
        if (linea == null || linea.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0");
        }
    }

    public void validarProducto(Producto producto, int idProducto) {
        if (producto == null) {
            throw new NoSuchElementException("Producto no encontrado con id: " + idProducto);
        }
    }

    public void validarStock(Producto producto, int cantidad) {
    if (producto == null) {
        throw new IllegalArgumentException("El producto no puede ser nulo");
    }
    if (producto.getStock() + cantidad < 0) {
        throw new IllegalStateException(
                "Stock inválido para el producto: " + producto.getNombre());
    }
}
}