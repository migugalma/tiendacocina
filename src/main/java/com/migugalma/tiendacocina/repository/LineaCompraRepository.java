package com.migugalma.tiendacocina.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.migugalma.tiendacocina.model.LineaCompra;

@Repository
public interface LineaCompraRepository extends JpaRepository<LineaCompra, Integer> {

    List<LineaCompra> findByIdCompra(int idCompra);

    boolean existsByIdProducto(int idProducto);
}