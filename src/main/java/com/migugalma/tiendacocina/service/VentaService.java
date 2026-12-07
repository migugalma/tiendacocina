package com.migugalma.tiendacocina.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.migugalma.tiendacocina.dto.VentaRequest;
import com.migugalma.tiendacocina.model.LineaVenta;
import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.model.Venta;
import com.migugalma.tiendacocina.repository.LineaVentaRepository;
import com.migugalma.tiendacocina.repository.ProductoRepository;
import com.migugalma.tiendacocina.repository.VentaRepository;
import com.migugalma.tiendacocina.util.ValidadorVenta;

@Service
@Transactional(readOnly = true)
public class VentaService {

    private final VentaRepository ventaRepository;
    private final LineaVentaRepository lineaVentaRepository;
    private final ProductoRepository productoRepository;
    private final ValidadorVenta validadorVenta;

    public VentaService(
            VentaRepository ventaRepository,
            LineaVentaRepository lineaVentaRepository,
            ProductoRepository productoRepository,
            ValidadorVenta validadorVenta) {
        this.ventaRepository = ventaRepository;
        this.lineaVentaRepository = lineaVentaRepository;
        this.productoRepository = productoRepository;
        this.validadorVenta = validadorVenta;
    }

    public List<Venta> listarTodas() {
        return ventaRepository.findAll();
    }

    public Venta obtenerPorId(int idVenta) {
        return ventaRepository.findById(idVenta)
                .orElseThrow(() -> new NoSuchElementException("Venta no encontrada con id: " + idVenta));
    }

    public List<LineaVenta> obtenerLineasPorVenta(int idVenta) {
        obtenerPorId(idVenta); // Valida que la venta exista
        return lineaVentaRepository.findByIdVenta(idVenta);
    }

    @Transactional
    public Venta registrarVenta(VentaRequest request) {
        validadorVenta.validarSolicitud(request);

        // 1. Validar productos y stock antes de guardar cambios
        List<Producto> productosAValidar = new ArrayList<>();
        for (LineaVenta linea : request.lineas()) {
            validadorVenta.validarLinea(linea);

            Producto producto = productoRepository.findById(linea.getIdProducto()).orElse(null);
            validadorVenta.validarProducto(producto, linea.getIdProducto());
            validadorVenta.validarStock(producto, linea.getCantidad());

            productosAValidar.add(producto);
        }

        // 2. Guardar la cabecera de Venta con importe inicial 0
        Venta venta = request.venta();
        venta.setIdVenta(0);
        venta.setPrecioTotal(0);
        Venta ventaGuardada = ventaRepository.save(venta);

        // 3. Guardar cada LineaVenta, calcular subtotales y descontar stock
        double totalVenta = 0;

        for (int i = 0; i < request.lineas().size(); i++) {
            LineaVenta linea = request.lineas().get(i);
            Producto producto = productosAValidar.get(i);

            double subtotal = producto.getPrecio() * linea.getCantidad();
            totalVenta += subtotal;

            producto.setStock(producto.getStock() - linea.getCantidad());
            productoRepository.save(producto);

            linea.setIdLineaVenta(0);
            linea.setIdVenta(ventaGuardada.getIdVenta());
            linea.setSubtotal(subtotal);
            lineaVentaRepository.save(linea);
        }

        // 4. Actualizar y guardar el precioTotal final de la Venta
        ventaGuardada.setPrecioTotal(totalVenta);
        return ventaRepository.save(ventaGuardada);
    }
}
