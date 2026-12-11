package com.campuslands.tienda.exception;

/**
 * Excepción lanzada cuando se intenta registrar un producto con un código ya existente.
 */
// Evita sobrescribir un producto existente si se repite el código en el inventario
public class ProductoDuplicadoException extends Exception {

    public ProductoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
