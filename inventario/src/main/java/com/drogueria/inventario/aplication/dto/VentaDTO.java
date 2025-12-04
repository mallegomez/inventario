package com.drogueria.inventario.aplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VentaDTO {
    Long id;
    LocalDate fecha;
    LocalTime hora;
    Integer cantidad;
    BigDecimal valorUnitario;
    BigDecimal valorTotal;
    Long idMedicamento;
    String nombreMedicamento;
    String labelMedicamento;
}
