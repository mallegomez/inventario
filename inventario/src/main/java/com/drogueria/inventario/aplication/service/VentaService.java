package com.drogueria.inventario.aplication.service;

import com.drogueria.inventario.aplication.dto.VentaDTO;
import com.drogueria.inventario.domain.exception.MedicamentoNoExisteException;
import com.drogueria.inventario.domain.exception.StockInsuficienteException;
import com.drogueria.inventario.domain.repository.MedicamentoRepository;
import com.drogueria.inventario.domain.repository.VentaRepository;
import com.drogueria.inventario.infraestructure.adapter.repository.MedicamentoJpaEntity;
import com.drogueria.inventario.infraestructure.adapter.repository.VentaJpaEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class VentaService {

    private final VentaRepository repository;
    private final MedicamentoRepository medicamentorepository;

    public VentaService(VentaRepository ventaRepository, MedicamentoRepository medicamentorepository) {
        this.repository = ventaRepository;
        this.medicamentorepository = medicamentorepository;
    }

    public List<VentaJpaEntity> findAll() {
        return repository.findAll();
    }

    public Optional<VentaJpaEntity> findById(Long id) {
        return repository.findById(id);
    }

    public List<VentaDTO> findByFechaBetweenWithMed(LocalDate fechaInicio, LocalDate fechaFin) {
        List<VentaJpaEntity> ventas = repository.findByFechaBetween(fechaInicio, fechaFin);
        return ventas.stream().map(v -> new VentaDTO(v.getId(), v.getFecha(), v.getHora(), v.getCantidad(), v.getValorUnitario(), v.getValorTotal(), v.getMedicamento().getId(), v.getMedicamento().getNombre(), v.getMedicamento().getLaboratorio())).toList();
    }

    public VentaJpaEntity save(VentaJpaEntity venta) {
        Optional<MedicamentoJpaEntity> medicamento = medicamentorepository.findById(venta.getMedicamento().getId());

        if (!medicamento.isPresent()) {
            throw new MedicamentoNoExisteException();
        }
        if (medicamento.get().getCantidad() < venta.getCantidad()) {
            throw new StockInsuficienteException();
        }

        BigDecimal total = venta.getValorUnitario().multiply(new BigDecimal(venta.getCantidad()));
        venta.setFecha(LocalDate.now());
        venta.setHora(LocalTime.now());
        venta.setValorTotal(total);

        medicamento.get().setCantidad(medicamento.get().getCantidad() - venta.getCantidad());

        return repository.save(venta);
    }

    public void delete(Long id) {
        repository.delete(id);
    }
}
