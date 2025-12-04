package com.drogueria.inventario.domain.repository;

import com.drogueria.inventario.infraestructure.adapter.repository.MedicamentoJpaEntity;


import java.util.List;
import java.util.Optional;

public interface MedicamentoRepository {
    List<MedicamentoJpaEntity> findAll();

    Optional<MedicamentoJpaEntity> findById(Long id);

    MedicamentoJpaEntity save(MedicamentoJpaEntity medicamento);

    void delete(Long id);
}
