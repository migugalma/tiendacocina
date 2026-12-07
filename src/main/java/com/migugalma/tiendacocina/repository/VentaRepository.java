package com.migugalma.tiendacocina.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.model.Venta;
import com.migugalma.tiendacocina.model.LineaVenta;

public interface VentaRepository extends JpaRepository<Producto,Integer> {};
