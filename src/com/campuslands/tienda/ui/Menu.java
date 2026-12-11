package com.campuslands.tienda.ui;

import com.campuslands.tienda.exception.ProductoDuplicadoException;
import com.campuslands.tienda.exception.ProductoNoEncontradoException;
import com.campuslands.tienda.exception.StockInsuficienteException;
import com.campuslands.tienda.model.Categoria;
import com.campuslands.tienda.model.DetalleVenta;
import com.campuslands.tienda.model.Producto;
import com.campuslands.tienda.model.Venta;
import com.campuslands.tienda.service.InventarioService;
import com.campuslands.tienda.service.VentaService;
import com.campuslands.tienda.util.MonedaUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

/**
 * Interfaz de consola para gestionar el inventario y las ventas de la tienda.
 */
public class Menu {

    private final InventarioService inventarioService;
    private final VentaService ventaService;
    private final Scanner scanner;

    public Menu(InventarioService inventarioService, VentaService ventaService, Scanner scanner) {
        this.inventarioService = inventarioService;
        this.ventaService = ventaService;
        this.scanner = scanner;
    }

    public void iniciar() {
        boolean continuar = true;
        // Mantenemos el ciclo activo hasta que el usuario elija 0 o termine la entrada
        while (continuar) {
            mostrarOpciones();
            if (!scanner.hasNextLine()) {
                break;
            }
            int opcion = leerEntero("");
            // Si escribió texto en vez de número, leerEntero avisa y vuelve al menú sin cerrar
            if (opcion == Integer.MIN_VALUE) {
                continue;
            }

            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> buscarProductoPorCodigo();
                case 3 -> listarProductos();
                case 4 -> listarProductosPorCategoria();
                case 5 -> actualizarStock();
                case 6 -> eliminarProducto();
                case 7 -> listarProductosConStockBajo();
                case 8 -> registrarVenta();
                case 9 -> verVentasRealizadas();
                case 10 -> mostrarValorTotalInventario();
                case 0 -> {
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    continuar = false;
                }
                default -> System.out.println("Opción no válida. Seleccione una opción del menú.");
            }
        }
    }

    private void mostrarOpciones() {
        System.out.println();
        System.out.println("===== TIENDA - INVENTARIO =====");
        System.out.println(" 1. Registrar producto");
        System.out.println(" 2. Buscar producto por código");
        System.out.println(" 3. Listar productos");
        System.out.println(" 4. Listar productos por categoría");
        System.out.println(" 5. Actualizar stock");
        System.out.println(" 6. Eliminar producto");
        System.out.println(" 7. Productos con stock bajo");
        System.out.println(" 8. Registrar venta");
        System.out.println(" 9. Ver ventas realizadas");
        System.out.println("10. Valor total del inventario");
        System.out.println(" 0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private void registrarProducto() {
        System.out.println("\n--- Registrar producto ---");
        try {
            String codigo = leerTexto("Código: ");
            String nombre = leerTexto("Nombre: ");
            Categoria categoria = leerCategoria();
            if (categoria == null) {
                return;
            }
            double precio = leerDouble("Precio: ");
            if (Double.isNaN(precio)) {
                return;
            }
            int stock = leerEntero("Stock inicial: ");
            if (stock == Integer.MIN_VALUE) {
                return;
            }

            Producto nuevo = new Producto(codigo, nombre, categoria, precio, stock);
            inventarioService.agregarProducto(nuevo);
            System.out.println("Producto registrado correctamente: " + nuevo);
        } catch (ProductoDuplicadoException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void buscarProductoPorCodigo() {
        System.out.println("\n--- Buscar producto por código ---");
        String codigo = leerTexto("Ingrese el código: ");
        try {
            Producto producto = inventarioService.buscarPorCodigo(codigo);
            System.out.println(producto);
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listarProductos() {
        System.out.println("\n--- Lista de productos ---");
        List<Producto> lista = inventarioService.listarProductos();
        if (lista.isEmpty()) {
            System.out.println("No hay productos registrados en el inventario.");
            return;
        }
        for (Producto producto : lista) {
            System.out.println(producto);
        }
    }

    private void listarProductosPorCategoria() {
        System.out.println("\n--- Listar productos por categoría ---");
        Categoria categoria = leerCategoria();
        if (categoria == null) {
            return;
        }
        List<Producto> filtrados = inventarioService.listarPorCategoria(categoria);
        if (filtrados.isEmpty()) {
            System.out.println("No hay productos en la categoría " + categoria + ".");
            return;
        }
        for (Producto producto : filtrados) {
            System.out.println(producto);
        }
    }

    private void actualizarStock() {
        System.out.println("\n--- Actualizar stock ---");
        String codigo = leerTexto("Código del producto: ");
        int cantidad = leerEntero("Cantidad a sumar o restar (use negativo para restar): ");
        if (cantidad == Integer.MIN_VALUE) {
            return;
        }
        try {
            inventarioService.actualizarStock(codigo, cantidad);
            Producto actualizado = inventarioService.buscarPorCodigo(codigo);
            System.out.println("Stock actualizado: " + actualizado);
        } catch (ProductoNoEncontradoException | StockInsuficienteException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void eliminarProducto() {
        System.out.println("\n--- Eliminar producto ---");
        String codigo = leerTexto("Código del producto a eliminar: ");
        try {
            inventarioService.eliminarProducto(codigo);
            System.out.println("Producto '" + codigo.trim().toUpperCase(Locale.ROOT) + "' eliminado correctamente.");
        } catch (ProductoNoEncontradoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listarProductosConStockBajo() {
        System.out.println("\n--- Productos con stock bajo ---");
        int minimo = leerEntero("Ingrese el stock mínimo: ");
        if (minimo == Integer.MIN_VALUE) {
            return;
        }
        try {
            List<Producto> bajos = inventarioService.productosConStockBajo(minimo);
            if (bajos.isEmpty()) {
                System.out.println("No hay productos con stock menor a " + minimo + ".");
                return;
            }
            for (Producto producto : bajos) {
                System.out.println(producto);
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void registrarVenta() {
        System.out.println("\n--- Registrar venta ---");
        // Guardamos los ítems en el orden en que el usuario los va agregando hasta escribir FIN
        Map<String, Integer> items = new LinkedHashMap<>();

        while (true) {
            String entrada = leerTexto("Código del producto (FIN para terminar): ");
            if (entrada.equalsIgnoreCase("FIN")) {
                break;
            }
            if (entrada.isEmpty()) {
                System.out.println("Debe ingresar un código de producto o FIN.");
                continue;
            }

            try {
                // Validamos de inmediato que el código exista antes de pedir la cantidad
                Producto producto = inventarioService.buscarPorCodigo(entrada);
                int cantidad = leerEntero("Cantidad: ");
                if (cantidad == Integer.MIN_VALUE) {
                    continue;
                }
                if (cantidad <= 0) {
                    System.out.println("Error: la cantidad debe ser mayor que 0.");
                    continue;
                }
                // Si el mismo código se repite en la misma compra, sumamos las unidades
                items.merge(producto.getCodigo(), cantidad, Integer::sum);
            } catch (ProductoNoEncontradoException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        if (items.isEmpty()) {
            System.out.println("Venta cancelada: no se agregaron productos.");
            return;
        }

        try {
            Venta venta = ventaService.registrarVenta(items);
            System.out.println("\nVenta #" + venta.getNumero() + " registrada");
            for (DetalleVenta detalle : venta.getDetalles()) {
                System.out.println(detalle);
            }
            System.out.printf("  %-28s %s%n", "TOTAL", MonedaUtil.formatear(venta.getTotal()));
        } catch (ProductoNoEncontradoException | StockInsuficienteException | IllegalArgumentException e) {
            System.out.println("No se pudo registrar la venta: " + e.getMessage());
        }
    }

    private void verVentasRealizadas() {
        System.out.println("\n--- Ventas realizadas ---");
        List<Venta> ventas = ventaService.listarVentas();
        if (ventas.isEmpty()) {
            System.out.println("Aún no se han registrado ventas.");
            return;
        }
        for (Venta venta : ventas) {
            System.out.println(venta);
            System.out.println("----------------------------------------");
        }
        System.out.println("Total vendido acumulado: " + MonedaUtil.formatear(ventaService.totalVendido()));
    }

    private void mostrarValorTotalInventario() {
        double total = inventarioService.valorTotalInventario();
        System.out.println("\nValor total del inventario: " + MonedaUtil.formatear(total));
    }

    // Leemos siempre con nextLine() para evitar que queden saltos de línea pendientes en el Scanner
    private String leerTexto(String etiqueta) {
        if (!etiqueta.isEmpty()) {
            System.out.print(etiqueta);
        }
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    private int leerEntero(String etiqueta) {
        String entrada = leerTexto(etiqueta);
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida: debe ingresar un número entero.");
            return Integer.MIN_VALUE;
        }
    }

    private double leerDouble(String etiqueta) {
        // Aceptamos coma o punto decimal para mayor comodidad al digitar precios
        String entrada = leerTexto(etiqueta).replace(',', '.');
        try {
            return Double.parseDouble(entrada);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida: debe ingresar un valor numérico.");
            return Double.NaN;
        }
    }

    private Categoria leerCategoria() {
        Categoria[] categorias = Categoria.values();
        System.out.println("Categorías disponibles:");
        for (int i = 0; i < categorias.length; i++) {
            System.out.println("  " + (i + 1) + ". " + categorias[i]);
        }
        String entrada = leerTexto("Seleccione categoría (número o nombre): ");
        if (entrada.isEmpty()) {
            System.out.println("Categoría inválida.");
            return null;
        }

        // Permitimos elegir tanto por el número del listado como escribiendo el nombre
        try {
            int indice = Integer.parseInt(entrada);
            if (indice >= 1 && indice <= categorias.length) {
                return categorias[indice - 1];
            }
        } catch (NumberFormatException ignored) {
            // Si no es un número, intentamos resolverla por nombre abajo
        }

        try {
            return Categoria.valueOf(entrada.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            System.out.println("Categoría inválida: " + entrada);
            return null;
        }
    }
}
