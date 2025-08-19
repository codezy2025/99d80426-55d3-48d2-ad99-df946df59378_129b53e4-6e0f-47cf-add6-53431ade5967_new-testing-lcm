package com.java.coreTemplate.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import com.java.coreTemplate.service.CalculatorModuleService;
import com.java.coreTemplate.model.dto.CalculatorModule;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/calculator-module")
public class CalculatorModuleController {
    
    private final CalculatorModuleService service;
    
    public CalculatorModuleController(CalculatorModuleService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CalculatorModule> create(@Valid @RequestBody CalculatorModule entity) {
        CalculatorModule savedEntity = service.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEntity);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CalculatorModule> getById(@PathVariable Long id) {
        return service.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Page<CalculatorModule>> getAll(
            @PageableDefault(size = 20, sort = "id") Pageable pageable) {
        Page<CalculatorModule> calculatorModules = service.findAll(pageable);
        return ResponseEntity.ok(calculatorModules);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CalculatorModule> update(
            @PathVariable Long id, 
            @Valid @RequestBody CalculatorModule entity) {
        return service.findById(id)
            .map(existingEntity -> {
                entity.setId(id);
                CalculatorModule updatedEntity = service.save(entity);
                return ResponseEntity.ok(updatedEntity);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.findById(id)
            .map(entity -> {
                service.deleteById(id);
                return ResponseEntity.noContent().<Void>build();
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CalculatorModule> partialUpdate(
            @PathVariable Long id,
            @RequestBody CalculatorModule partialEntity) {
        return service.partialUpdate(id, partialEntity)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search")
    public ResponseEntity<Page<CalculatorModule>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String type,
            @PageableDefault(size = 20) Pageable pageable) {
        Page<CalculatorModule> results = service.search(name, type, pageable);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Calculator Module API is running");
    }
}