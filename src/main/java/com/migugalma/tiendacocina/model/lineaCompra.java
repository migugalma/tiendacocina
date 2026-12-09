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
@Table(name = "LineaCompra")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LineaCompra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idLineaCompra")
    private int idLineaCompra;

    @Column(name = "idCompra")
    private int idCompra;

    @Column(name = "idProducto")
    private int idProducto;

    @Column(name = "cantidad")
    private int cantidad;

    @Column(name = "subtotal")
    private double subtotal;
}