package com.drogueria.inventario.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Venta {
    Long id;
    LocalDateTime fecha;
    LocalTime hora;
    Integer cantidad;
    BigDecimal valorUnitario;
    BigDecimal valorTotal;
    Long idMedicamento;
}
