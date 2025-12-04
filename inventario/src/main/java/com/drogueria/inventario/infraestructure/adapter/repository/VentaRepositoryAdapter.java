package com.drogueria.inventario.infraestructure.adapter.repository;

import com.drogueria.inventario.domain.repository.VentaRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class VentaRepositoryAdapter implements VentaRepository {

    private final JpaVentaRepository repo;

    public VentaRepositoryAdapter(JpaVentaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<VentaJpaEntity> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<VentaJpaEntity> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public List<VentaJpaEntity> findByFechaBetween(LocalDate fechaInicio, LocalDate fechaFin) {
        return repo.findByFechaBetween(fechaInicio,fechaFin);
    }

    @Override
    public VentaJpaEntity save(VentaJpaEntity v) {
        return repo.save(v);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
