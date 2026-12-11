package com.campuslands.tienda.model;

import com.campuslands.tienda.util.MonedaUtil;
import java.util.Locale;

/**
 * Representa un producto disponible en el inventario de la tienda.
 */
public class Producto {

    // El código identifica de forma única al producto, así que no tiene setter
    private final String codigo;
    private String nombre;
    private Categoria categoria;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, Categoria categoria, double precio, int stock) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código del producto no puede estar vacío.");
        }
        // Normalizamos el código sin espacios extra y en mayúsculas para evitar inconsistencias
        this.codigo = codigo.trim().toUpperCase(Locale.ROOT);
        // Reutilizamos los setters para que apliquen las mismas validaciones desde el constructor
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
        // Evitamos precios en cero, negativos o valores numéricos inválidos (NaN/Infinito)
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
        // Alineamos las columnas para que se vea ordenado al listar varios productos en consola
        return String.format(
                "[%s] %-20s | %-10s | Precio: %-10s | Stock: %d",
                codigo, nombre, categoria, MonedaUtil.formatear(precio), stock
        );
    }
}
