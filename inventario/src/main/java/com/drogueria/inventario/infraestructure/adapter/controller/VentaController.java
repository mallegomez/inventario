package com.drogueria.inventario.infraestructure.adapter.controller;

import com.drogueria.inventario.aplication.dto.VentaDTO;
import com.drogueria.inventario.aplication.service.VentaService;
import com.drogueria.inventario.infraestructure.adapter.repository.VentaJpaEntity;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    private final VentaService service;

    public VentaController(VentaService service) {
        this.service = service;
    }

    @GetMapping
    public List<VentaJpaEntity> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<VentaJpaEntity> findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @GetMapping("/{fechainicio}/{fechafin}")
    public List<VentaDTO> findByFecha(@PathVariable("fechainicio") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechainicio,
                                      @PathVariable("fechafin") @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate fechafin) {
        return service.findByFechaBetweenWithMed(fechainicio, fechafin);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public VentaJpaEntity save(@RequestBody VentaJpaEntity v) {
        return service.save(v);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable("id") Long id) {
        service.delete(id);
    }
}
