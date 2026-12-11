package com.campuslands.tienda.service;

import com.campuslands.tienda.exception.ProductoDuplicadoException;
import com.campuslands.tienda.exception.ProductoNoEncontradoException;
import com.campuslands.tienda.exception.StockInsuficienteException;
import com.campuslands.tienda.model.Categoria;
import com.campuslands.tienda.model.Producto;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Servicio encargado de administrar el catálogo y el stock de productos de la tienda.
 */
public class InventarioService {

    // LinkedHashMap permite buscar por código en O(1) y conserva el orden en que se registran
    private final Map<String, Producto> productos = new LinkedHashMap<>();

    public InventarioService() {
        cargarDatosIniciales();
    }

    // Cargamos los 5 productos base pedidos para iniciar el sistema listos para probar
    private void cargarDatosIniciales() {
        Producto[] iniciales = {
                new Producto("P001", "Arroz 500 g", Categoria.ALIMENTOS, 3500, 20),
                new Producto("P002", "Gaseosa 1,5 L", Categoria.BEBIDAS, 4200, 12),
                new Producto("P003", "Cuaderno 100 hojas", Categoria.PAPELERIA, 5000, 3),
                new Producto("P004", "Jabón en barra", Categoria.ASEO, 2800, 15),
                new Producto("P005", "Leche 1 L", Categoria.ALIMENTOS, 4500, 2)
        };
        for (Producto p : iniciales) {
            productos.put(p.getCodigo(), p);
        }
    }

    // Unificamos el código sin espacios y en mayúsculas para evitar fallos si escriben p001 o P001
    private String normalizarCodigo(String codigo) {
        return codigo == null ? "" : codigo.trim().toUpperCase(Locale.ROOT);
    }

    public void agregarProducto(Producto p) throws ProductoDuplicadoException {
        if (p == null) {
            throw new IllegalArgumentException("El producto no puede ser nulo.");
        }
        String clave = normalizarCodigo(p.getCodigo());
        if (productos.containsKey(clave)) {
            throw new ProductoDuplicadoException("Ya existe un producto registrado con el código: " + clave);
        }
        productos.put(clave, p);
    }

    public Producto buscarPorCodigo(String codigo) throws ProductoNoEncontradoException {
        String clave = normalizarCodigo(codigo);
        Producto producto = productos.get(clave);
        if (producto == null) {
            throw new ProductoNoEncontradoException("No se encontró ningún producto con el código: " + codigo);
        }
        return producto;
    }

    public List<Producto> listarProductos() {
        // Devolvemos una copia en lista para no exponer el mapa interno directamente
        return new ArrayList<>(productos.values());
    }

    public List<Producto> listarPorCategoria(Categoria c) {
        if (c == null) {
            throw new IllegalArgumentException("La categoría no puede ser nula.");
        }
        List<Producto> filtrados = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getCategoria() == c) {
                filtrados.add(p);
            }
        }
        return filtrados;
    }

    public void actualizarStock(String codigo, int cantidad)
            throws ProductoNoEncontradoException, StockInsuficienteException {
        Producto producto = buscarPorCodigo(codigo);
        int nuevoStock = producto.getStock() + cantidad;
        // Validamos antes de asignar para garantizar que el stock nunca quede negativo
        if (nuevoStock < 0) {
            throw new StockInsuficienteException(
                    "Stock insuficiente para '" + producto.getNombre() + "' (" + producto.getCodigo()
                            + "). Stock actual: " + producto.getStock() + ", ajuste solicitado: " + cantidad
            );
        }
        producto.setStock(nuevoStock);
    }

    public void eliminarProducto(String codigo) throws ProductoNoEncontradoException {
        String clave = normalizarCodigo(codigo);
        // Map.remove devuelve null si la clave no existía, así detectamos si faltaba el producto
        if (productos.remove(clave) == null) {
            throw new ProductoNoEncontradoException("No se encontró ningún producto con el código: " + codigo);
        }
    }

    public List<Producto> productosConStockBajo(int minimo) {
        if (minimo < 0) {
            throw new IllegalArgumentException("El stock mínimo no puede ser negativo.");
        }
        List<Producto> bajos = new ArrayList<>();
        for (Producto p : productos.values()) {
            if (p.getStock() < minimo) {
                bajos.add(p);
            }
        }
        return bajos;
    }

    public double valorTotalInventario() {
        double total = 0;
        for (Producto p : productos.values()) {
            total += p.getPrecio() * p.getStock();
        }
        return total;
    }
}
