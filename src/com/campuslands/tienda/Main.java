package com.campuslands.tienda;

import com.campuslands.tienda.service.InventarioService;
import com.campuslands.tienda.service.VentaService;
import com.campuslands.tienda.ui.Menu;
import java.util.Scanner;

/**
 * Punto de entrada de la aplicación de consola de inventario y ventas de la tienda.
 */
public class Main {

    public static void main(String[] args) {
        // Inicializamos los servicios con los productos precargados y abrimos el menú principal
        InventarioService inventarioService = new InventarioService();
        VentaService ventaService = new VentaService(inventarioService);

        try (Scanner scanner = new Scanner(System.in)) {
            Menu menu = new Menu(inventarioService, ventaService, scanner);
            menu.iniciar();
        }
    }
}
