package com.migugalma.tiendacocina.dto;

import java.util.List;
import com.migugalma.tiendacocina.model.LineaVenta;
import com.migugalma.tiendacocina.model.Venta;

public record VentaRequest(Venta venta, List<LineaVenta> lineas) {}
