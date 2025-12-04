package com.drogueria.inventario.infraestructure.adapter.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

 @Repository
 public interface JpaMedicamentoRepository extends JpaRepository<MedicamentoJpaEntity, Long> {}


