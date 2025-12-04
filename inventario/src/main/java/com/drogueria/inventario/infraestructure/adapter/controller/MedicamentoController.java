package com.drogueria.inventario.infraestructure.adapter.controller;

import com.drogueria.inventario.aplication.service.MedicamentoService;
import com.drogueria.inventario.infraestructure.adapter.repository.MedicamentoJpaEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/api/medicamentos")
public class MedicamentoController {

    private final MedicamentoService service;

    public MedicamentoController(MedicamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<MedicamentoJpaEntity> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Optional<MedicamentoJpaEntity> findById(@PathVariable("id") Long id) {
        return service.findById(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public MedicamentoJpaEntity save(@RequestBody MedicamentoJpaEntity m) {
        return service.save(m);
    }

    @PutMapping("/{id}")
    public MedicamentoJpaEntity update(@RequestBody MedicamentoJpaEntity m, @PathVariable("id") Long id) {
        return service.update(m, id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Long id) {
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}