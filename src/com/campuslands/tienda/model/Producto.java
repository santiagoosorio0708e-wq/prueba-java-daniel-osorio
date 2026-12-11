package com.campuslands.tienda.model;

import com.campuslands.tienda.util.MonedaUtil;
import java.util.Locale;

/**
 * Representa un producto disponible en el inventario de la tienda.
 */
public class Producto {

    private final String codigo;
    private String nombre;
    private Categoria categoria;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, Categoria categoria, double precio, int stock) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del producto no puede estar vacío.");
        }
        this.codigo = codigo.trim().toUpperCase(Locale.ROOT);
        setNombre(nombre);
        setCategoria(categoria);
        setPrecio(precio);
        setStock(stock);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("La categoría del producto no puede ser nula.");
        }
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0 || Double.isNaN(precio) || Double.isInfinite(precio)) {
            throw new IllegalArgumentException("El precio del producto debe ser mayor que 0.");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock del producto no puede ser negativo.");
        }
        this.stock = stock;
    }

    @Override
    public String toString() {
        return String.format(
                "[%s] %-20s | %-10s | Precio: %-10s | Stock: %d",
                codigo, nombre, categoria, MonedaUtil.formatear(precio), stock
        );
    }
}
