package com.migugalma.tiendacocina.dto;

import java.util.List;

import com.migugalma.tiendacocina.model.Compra;
import com.migugalma.tiendacocina.model.LineaCompra;

public record CompraRequest(Compra compra, List<LineaCompra> lineas) {}