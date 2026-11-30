package com.migugalma.tiendacocina.model;

import java.lang.annotation.Inherited;

import javax.annotation.processing.Generated;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

//Creacion de la clase lineaVenta
//Este despues de mostrara en el JSON desde un Array

public class lineaVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idLineaVenta;

    private int idVenta;
    private int idProducto;
    private int cantidad;
    private double subtotal;

} 