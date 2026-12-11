package com.campuslands.tienda.model;

import com.campuslands.tienda.util.MonedaUtil;

/**
 * Representa una línea de detalle dentro de una venta.
 */
public class DetalleVenta {

    private final Producto producto;
    private final int cantidad;

    public DetalleVenta(Producto producto, int cantidad) {
        // Validamos antes de guardar para no tener líneas de venta incompletas o con cantidad cero
        if (producto == null) {
            throw new IllegalArgumentException("El producto del detalle no puede ser nulo.");
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad vendida debe ser mayor que 0.");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    // Calcula el valor de esta línea multiplicando el precio unitario por las unidades vendidas
    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return String.format(
                "  %-22s x%-4d %s",
                producto.getNombre(), cantidad, MonedaUtil.formatear(getSubtotal())
        );
    }
}
