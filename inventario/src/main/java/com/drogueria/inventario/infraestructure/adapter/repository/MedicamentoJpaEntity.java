package com.drogueria.inventario.infraestructure.adapter.repository;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "medicamentos")
public class MedicamentoJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NonNull
    private String nombre;
    @NonNull
    private String laboratorio;
    @NonNull
    private LocalDate fechaFabricacion;
    @NonNull
    private LocalDate fechaVencimiento;
    @NonNull
    private Integer cantidad;
    @NonNull
    private BigDecimal valorUnitario;
}
