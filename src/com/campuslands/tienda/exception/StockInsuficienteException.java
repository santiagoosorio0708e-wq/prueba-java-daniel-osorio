package com.campuslands.tienda.exception;

/**
 * Excepción lanzada cuando el stock disponible no alcanza para cubrir una operación o venta.
 */
// Se lanza antes de descontar inventario para impedir saldos negativos o ventas incompletas
public class StockInsuficienteException extends Exception {

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
