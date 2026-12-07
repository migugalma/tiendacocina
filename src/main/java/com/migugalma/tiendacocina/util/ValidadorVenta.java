package com.migugalma.tiendacocina.util;

import java.util.NoSuchElementException;

import org.springframework.stereotype.Component;

import com.migugalma.tiendacocina.dto.VentaRequest;
import com.migugalma.tiendacocina.model.LineaVenta;
import com.migugalma.tiendacocina.model.Producto;

@Component
public class ValidadorVenta {

    public void validarSolicitud(VentaRequest request) {
        if (request == null || request.venta() == null) {
            throw new IllegalArgumentException("Los datos de la venta son obligatorios");
        }
        if (request.lineas() == null || request.lineas().isEmpty()) {
            throw new IllegalArgumentException("La venta debe tener al menos una línea de producto");
        }
    }

    public void validarLinea(LineaVenta linea) {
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
        if (producto.getStock() < cantidad) {
            throw new IllegalStateException(
                    "Stock insuficiente para el producto: " + producto.getNombre());
        }
    }
}