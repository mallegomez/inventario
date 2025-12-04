package com.drogueria.inventario.domain.exception;

public class StockInsuficienteException extends RuntimeException {
    public StockInsuficienteException() {
        super("No hay suficiente stock para la venta");
    }
}
