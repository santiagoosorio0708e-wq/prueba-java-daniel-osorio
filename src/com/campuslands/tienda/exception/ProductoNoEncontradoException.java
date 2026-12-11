package com.campuslands.tienda.exception;

/**
 * Excepción lanzada cuando no se encuentra un producto con el código solicitado.
 */
// Heredamos de Exception para obligar a manejar el error en el menú cuando un código no exista
public class ProductoNoEncontradoException extends Exception {

    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
