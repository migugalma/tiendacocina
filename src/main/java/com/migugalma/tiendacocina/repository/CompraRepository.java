package com.migugalma.tiendacocina.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.model.Compra;
import com.migugalma.tiendacocina.model.LineaCompra;

public interface CompraRepository extends JpaRepository<Compra,Integer> {};
