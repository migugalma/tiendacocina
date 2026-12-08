package com.migugalma.tiendacocina.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.migugalma.tiendacocina.model.Compra;

public interface CompraRepository extends JpaRepository<Compra, Integer> {
}