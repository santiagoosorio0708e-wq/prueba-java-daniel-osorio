package com.campuslands.tienda.service;

import com.campuslands.tienda.exception.ProductoNoEncontradoException;
import com.campuslands.tienda.exception.StockInsuficienteException;
import com.campuslands.tienda.model.DetalleVenta;
import com.campuslands.tienda.model.Producto;
import com.campuslands.tienda.model.Venta;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Servicio encargado de registrar y consultar las ventas de la tienda.
 */
public class VentaService {

    private final InventarioService inventarioService;
    // ArrayList guarda el historial de ventas en el orden cronológico en que se emitieron
    private final List<Venta> ventas = new ArrayList<>();
    private int siguienteNumeroVenta = 1;

    public VentaService(InventarioService inventarioService) {
        if (inventarioService == null) {
            throw new IllegalArgumentException("El servicio de inventario no puede ser nulo.");
        }
        this.inventarioService = inventarioService;
    }

    /**
     * Registra una venta de forma atómica: valida todos los productos y su stock antes de descontar.
     */
    public Venta registrarVenta(Map<String, Integer> items)
            throws ProductoNoEncontradoException, StockInsuficienteException {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("La venta debe incluir al menos un producto.");
        }

        // Consolidamos códigos repetidos (ignorando mayúsculas) antes de validar el stock total pedido
        Map<String, Integer> cantidadesConsolidadas = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            String codigo = entry.getKey() == null ? "" : entry.getKey().trim().toUpperCase(Locale.ROOT);
            Integer cantidad = entry.getValue();
            if (cantidad == null || cantidad <= 0) {
                throw new IllegalArgumentException("La cantidad para el producto '" + codigo + "' debe ser mayor que 0.");
            }
            cantidadesConsolidadas.merge(codigo, cantidad, Integer::sum);
        }

        // Primera pasada: comprobamos que todos los productos existan y tengan stock suficiente sin tocar nada aún
        List<DetalleVenta> detalles = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : cantidadesConsolidadas.entrySet()) {
            Producto producto = inventarioService.buscarPorCodigo(entry.getKey());
            int cantidadSolicitada = entry.getValue();
            if (producto.getStock() < cantidadSolicitada) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para '" + producto.getNombre() + "' (" + producto.getCodigo()
                                + "). Disponible: " + producto.getStock() + ", solicitado: " + cantidadSolicitada
                );
            }
            detalles.add(new DetalleVenta(producto, cantidadSolicitada));
        }

        // Segunda pasada: ya verificado todo, descontamos el stock y guardamos la venta
        for (DetalleVenta detalle : detalles) {
            inventarioService.actualizarStock(detalle.getProducto().getCodigo(), -detalle.getCantidad());
        }

        Venta venta = new Venta(siguienteNumeroVenta++, LocalDateTime.now(), detalles);
        ventas.add(venta);
        return venta;
    }

    public List<Venta> listarVentas() {
        return Collections.unmodifiableList(new ArrayList<>(ventas));
    }

    public double totalVendido() {
        double total = 0;
        for (Venta venta : ventas) {
            total += venta.getTotal();
        }
        return total;
    }
}
