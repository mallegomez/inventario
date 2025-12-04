package com.drogueria.inventario.infraestructure.adapter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface JpaVentaRepository extends JpaRepository<VentaJpaEntity, Long> {
    List<VentaJpaEntity> findByFechaBetween(LocalDate fechaInicioDate, LocalDate fechaFin);
}

