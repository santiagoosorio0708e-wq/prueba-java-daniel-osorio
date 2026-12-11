package com.campuslands.tienda.model;

import com.campuslands.tienda.util.MonedaUtil;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Representa una venta registrada en la tienda con su consecutivo, fecha y detalles.
 */
public class Venta {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final int numero;
    private final LocalDateTime fecha;
    private final List<DetalleVenta> detalles;

    public Venta(int numero, LocalDateTime fecha, List<DetalleVenta> detalles) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El número de venta debe ser mayor que 0.");
        }
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha de la venta no puede ser nula.");
        }
        if (detalles == null || detalles.isEmpty()) {
            throw new IllegalArgumentException("La venta debe contener al menos un detalle.");
        }
        this.numero = numero;
        this.fecha = fecha;
        // Hacemos una copia inmutable para que nadie pueda alterar los detalles desde afuera
        this.detalles = Collections.unmodifiableList(new ArrayList<>(detalles));
    }

    public int getNumero() {
        return numero;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public List<DetalleVenta> getDetalles() {
        return detalles;
    }

    // Suma los subtotales de cada producto incluido en la venta
    public double getTotal() {
        double total = 0;
        for (DetalleVenta detalle : detalles) {
            total += detalle.getSubtotal();
        }
        return total;
    }

    @Override
    public String toString() {
        // Armamos el recibo línea por línea con la fecha formateada y el total al final
        StringBuilder sb = new StringBuilder();
        sb.append("Venta #").append(numero)
          .append(" (").append(fecha.format(FORMATO_FECHA)).append(")\n");
        for (DetalleVenta detalle : detalles) {
            sb.append(detalle).append("\n");
        }
        sb.append(String.format("  %-28s %s", "TOTAL", MonedaUtil.formatear(getTotal())));
        return sb.toString();
    }
}
