package com.migugalma.tiendacocina.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.migugalma.tiendacocina.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    List<Producto> findByIdProducto(int idProducto);

    boolean existsByNombreIgnoreCase(String nombre);
}