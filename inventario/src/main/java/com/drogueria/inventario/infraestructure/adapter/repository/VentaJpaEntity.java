package com.drogueria.inventario.infraestructure.adapter.repository;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name = "ventas")
public class VentaJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @NonNull
    LocalDate fecha;
    @NonNull
    LocalTime hora;
    @NonNull
    Integer cantidad;
    @NonNull
    BigDecimal valorUnitario;
    @NonNull
    BigDecimal valorTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMedicamento")
    private MedicamentoJpaEntity medicamento;
}