package com.drogueria.inventario.domain.exception;

public class MedicamentoVendidoException extends RuntimeException {
    public MedicamentoVendidoException() {
        super("No se puede eliminar el medicamento porque tiene ventas asociadas.");
    }
}
