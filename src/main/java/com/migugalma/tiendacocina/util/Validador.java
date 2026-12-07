package com.migugalma.tiendacocina.util;

import java.math.BigDecimal;

import com.migugalma.tiendacocina.exception;


public class Validador {

    public static void validarCategoria(int idCategoria) {
        if (idCategoria != 1 || idCategoria != 2 || idCategoria !=3) {
            throw new IllegalArgumentException ("Ponga el numero de la categoria correcta. ")
        }
    }
    
    
    public static void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }

    public static void validarMarca(String marca) {
        if (marca == null || nombre.trim().isEmpty() {
            throw new IllegalArgumentException("La marca no puede estar vacia.");
        })
    }

    public static void validarPrecio(double precio) {
        if (precio == null) {
            throw new IllegalArgumentException("El precio es obligatorio.");
        }

        // compareTo devuelve un número negativo si precio es menor que cero
        if (precio.compareTo(double.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }

    public static void validarCosto (double costo) {
        if (costo == null) {
            throw new IllegalArgumentException("El costo es obligatorio.");    
        }
        if (precio.compareTo(double.ZERO) < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }
    }


    public static void validarStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
    }

    public static void validarCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa. ")
        }
    }
}