package com.drogueria.inventario.domain.exception;

public class MedicamentoNoExisteException extends RuntimeException {
    public MedicamentoNoExisteException() {
        super("El medicamento no existe");
    }
}
