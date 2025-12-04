package com.drogueria.inventario.aplication.service;

import com.drogueria.inventario.domain.exception.MedicamentoVendidoException;
import com.drogueria.inventario.domain.repository.MedicamentoRepository;
import com.drogueria.inventario.infraestructure.adapter.repository.MedicamentoJpaEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicamentoService {

    private final MedicamentoRepository repository;

    public MedicamentoService(MedicamentoRepository r) {
        this.repository = r;
    }

    public List<MedicamentoJpaEntity> findAll() {
        return repository.findAll();
    }

    public Optional<MedicamentoJpaEntity> findById(Long id) {
        return repository.findById(id);
    }

    public MedicamentoJpaEntity save(MedicamentoJpaEntity venta) {
        return repository.save(venta);
    }

    public MedicamentoJpaEntity update(MedicamentoJpaEntity newmedicamento, Long id) {
        MedicamentoJpaEntity medicamento = repository.findById(id).orElse(null);
        medicamento.setNombre(newmedicamento.getNombre());
        medicamento.setLaboratorio(newmedicamento.getLaboratorio());
        medicamento.setFechaFabricacion(newmedicamento.getFechaFabricacion());
        medicamento.setFechaVencimiento(newmedicamento.getFechaVencimiento());
        medicamento.setCantidad(newmedicamento.getCantidad());
        medicamento.setValorUnitario(newmedicamento.getValorUnitario());
        return this.repository.save(medicamento);
    }

    public void delete(Long id) {
        try {
            repository.delete(id);
        } catch (DataIntegrityViolationException e) {
            throw new MedicamentoVendidoException();
        }
    }
}
