package com.drogueria.inventario.domain.repository;

import com.drogueria.inventario.infraestructure.adapter.repository.VentaJpaEntity;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface VentaRepository {
    List<VentaJpaEntity> findAll();

    Optional<VentaJpaEntity> findById(Long id);

    VentaJpaEntity save(VentaJpaEntity venta);

    List<VentaJpaEntity> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin);

    void delete(Long id);
}
