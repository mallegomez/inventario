package com.drogueria.inventario.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Medicamento {
    private Long id;
    private String nombre;
    private String laboratorio;
    private LocalDate fechaFabricacion;
    private LocalDate fechaVencimiento;
    private Integer cantidad;
    private BigDecimal valorUnitario;


}
