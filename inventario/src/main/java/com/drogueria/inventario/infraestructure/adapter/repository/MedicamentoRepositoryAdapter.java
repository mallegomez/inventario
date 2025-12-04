package com.drogueria.inventario.infraestructure.adapter.repository;

import com.drogueria.inventario.domain.repository.MedicamentoRepository;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class MedicamentoRepositoryAdapter implements MedicamentoRepository {

    private final JpaMedicamentoRepository repo;

    public MedicamentoRepositoryAdapter(JpaMedicamentoRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<MedicamentoJpaEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<MedicamentoJpaEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public MedicamentoJpaEntity save(MedicamentoJpaEntity medicamento) {
        return repo.save(medicamento);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}