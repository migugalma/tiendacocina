package com.migugalma.tiendacocina.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Producto")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProducto")
    private int idProducto;

    @Column(name = "idCategoria", nullable = false)
    private int idCategoria;

    @Column(name = "nombre", nullable = false, length = 45)
    private String nombre;

    @Column(name = "marca", length = 45)
    private String marca;

    @Column(name = "precio", nullable = false)
    private double precio;

    @Column(name = "costo", nullable = false)
    private double costo;

    @Column(name = "stock")
    private int stock;
}