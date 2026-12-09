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
@Table(name = "LineaVenta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LineaVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idLineaVenta")
    private int idLineaVenta;

    @Column(name = "idVenta", nullable = false)
    private int idVenta;

    @Column(name = "idProducto", nullable = false)
    private int idProducto;

    @Column(name = "cantidad", nullable = false)
    private int cantidad;

    @Column(name = "subtotal")
    private double subtotal;
}