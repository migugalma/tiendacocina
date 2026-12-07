package com.migugalma.tiendacocina.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.migugalma.tiendacocina.dto.CompraRequest;
import com.migugalma.tiendacocina.model.LineaCompra;
import com.migugalma.tiendacocina.model.Producto;
import com.migugalma.tiendacocina.model.Compra;
import com.migugalma.tiendacocina.repository.LineaCompraRepository;
import com.migugalma.tiendacocina.repository.ProductoRepository;
import com.migugalma.tiendacocina.repository.CompraRepository;
import com.migugalma.tiendacocina.util.ValidadorCompra;

@Service
@Transactional(readOnly = true)
public class CompraService {

    private final CompraRepository CompraRepository;
    private final LineaCompraRepository lineaCompraRepository;
    private final ProductoRepository productoRepository;
    private final ValidadorCompra validadorCompra;

    public CompraService(
            CompraRepository CompraRepository,
            LineaCompraRepository lineaCompraRepository,
            ProductoRepository productoRepository,
            ValidadorCompra validadorCompra) {
        this.CompraRepository = CompraRepository;
        this.lineaCompraRepository = lineaCompraRepository;
        this.productoRepository = productoRepository;
        this.validadorCompra = validadorCompra;
    }

    public List<Compra> listarTodas() {
        return CompraRepository.findAll();
    }

    public Compra obtenerPorId(int idCompra) {
        return CompraRepository.findById(idCompra)
                .orElseThrow(() -> new NoSuchElementException("Compra no encontrada con id: " + idCompra));
    }

    public List<LineaCompra> obtenerLineasPorCompra(int idCompra) {
        obtenerPorId(idCompra);
        return lineaCompraRepository.findByIdCompra(idCompra);
    }

    @Transactional
    public Compra registrarCompra(CompraRequest request) {
        validadorCompra.validarSolicitud(request);

        // 1. Validar productos y stock antes de guardar cambios
        List<Producto> productosAValidar = new ArrayList<>();
        for (LineaCompra linea : request.lineas()) {
            validadorCompra.validarLinea(linea);

            Producto producto = productoRepository.findById(linea.getIdProducto()).orElse(null);
            validadorCompra.validarProducto(producto, linea.getIdProducto());
            validadorCompra.validarStock(producto, linea.getCantidad());

            productosAValidar.add(producto);
        }

        // Guardar la cabecera de Compra con importe inicial 0
        Compra Compra = request.Compra();
        Compra.setIdCompra(0);
        Compra.setPrecioTotal(0);
        Compra CompraGuardada = CompraRepository.save(Compra);

        // 3. Guardar cada LineaCompra, calcular subtotales y descontar stock
        double totalCompra = 0;

        for (int i = 0; i < request.lineas().size(); i++) {
            LineaCompra linea = request.lineas().get(i);
            Producto producto = productosAValidar.get(i);

            double subtotal = producto.getPrecio() * linea.getCantidad();
            totalCompra += subtotal;

            producto.setStock(producto.getStock() + linea.getCantidad());
            productoRepository.save(producto);

            linea.setIdLineaCompra(0);
            linea.setIdCompra(CompraGuardada.getIdCompra());
            linea.setSubtotal(subtotal);
            lineaCompraRepository.save(linea);
        }

        // 4. Actualizar y guardar el precioTotal final de la Compra
        CompraGuardada.setPrecioTotal(totalCompra);
        return CompraRepository.save(CompraGuardada);
    }
}