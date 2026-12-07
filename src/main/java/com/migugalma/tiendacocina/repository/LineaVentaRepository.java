package com.migugalma.tiendacocina.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.migugalma.tiendacocina.model.LineaVenta;

@Repository
public interface LineaVentaRepository extends JpaRepository<LineaVenta, Integer> {

    List<LineaVenta> findByIdVenta(int idVenta);

    boolean existsByIdProducto(int idProducto);
}