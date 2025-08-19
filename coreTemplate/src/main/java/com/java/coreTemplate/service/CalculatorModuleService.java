package com.java.coreTemplate.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.java.coreTemplate.repository.CalculatorModuleRepository;
import com.java.coreTemplate.model.dto.CalculatorModule;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CalculatorModuleService {
    
    private final CalculatorModuleRepository repository;

    @Transactional
    @CacheEvict(value = "calculatorModules", allEntries = true)
    public CalculatorModule save(CalculatorModule entity) {
        log.info("Saving CalculatorModule: {}", entity);
        entity.setCreatedDate(LocalDateTime.now());
        entity.setLastModifiedDate(LocalDateTime.now());
        return repository.save(entity);
    }

    @Transactional
    @CacheEvict(value = "calculatorModules", allEntries = true)
    public CalculatorModule update(Long id, CalculatorModule entity) {
        log.info("Updating CalculatorModule with ID: {}", id);
        CalculatorModule existing = findById(id)
            .orElseThrow(() -> new EntityNotFoundException("CalculatorModule not found with id: " + id));
        
        entity.setId(id);
        entity.setLastModifiedDate(LocalDateTime.now());
        entity.setCreatedDate(existing.getCreatedDate());
        return repository.save(entity);
    }

    @Cacheable(value = "calculatorModules", key = "#id")
    public Optional<CalculatorModule> findById(Long id) {
        log.debug("Finding CalculatorModule by ID: {}", id);
        return repository.findById(id);
    }

    @Cacheable("calculatorModules")
    public List<CalculatorModule> findAll() {
        log.debug("Finding all CalculatorModules");
        return repository.findAll();
    }

    public Page<CalculatorModule> findAll(Pageable pageable) {
        log.debug("Finding all CalculatorModules with pagination: {}", pageable);
        return repository.findAll(pageable);
    }

    public List<CalculatorModule> findAll(Sort sort) {
        log.debug("Finding all CalculatorModules with sorting: {}", sort);
        return repository.findAll(sort);
    }

    @Cacheable(value = "calculatorModules", key = "'active'")
    public List<CalculatorModule> findAllActive() {
        log.debug("Finding all active CalculatorModules");
        return repository.findByIsActiveTrue();
    }

    public Page<CalculatorModule> findAllActive(Pageable pageable) {
        log.debug("Finding all active CalculatorModules with pagination: {}", pageable);
        return repository.findByIsActiveTrue(pageable);
    }

    @Transactional
    @CacheEvict(value = "calculatorModules", allEntries = true)
    public void deleteById(Long id) {
        log.info("Deleting CalculatorModule with ID: {}", id);
        repository.deleteById(id);
    }

    @Transactional
    @CacheEvict(value = "calculatorModules", allEntries = true)
    public void softDeleteById(Long id) {
        log.info("Soft deleting CalculatorModule with ID: {}", id);
        repository.findById(id).ifPresent(entity -> {
            entity.setActive(false);
            entity.setLastModifiedDate(LocalDateTime.now());
            repository.save(entity);
        });
    }

    @Cacheable(value = "calculatorModules", key = "'count'")
    public long count() {
        log.debug("Counting CalculatorModules");
        return repository.count();
    }

    public long countActive() {
        log.debug("Counting active CalculatorModules");
        return repository.countByIsActiveTrue();
    }

    @Cacheable(value = "calculatorModules", key = "#name")
    public Optional<CalculatorModule> findByName(String name) {
        log.debug("Finding CalculatorModule by name: {}", name);
        return repository.findByName(name);
    }

    @Cacheable(value = "calculatorModules", key = "'recent'")
    public List<CalculatorModule> findRecent(int limit) {
        log.debug("Finding recent CalculatorModules with limit: {}", limit);
        return repository.findTopNByOrderByCreatedDateDesc(limit);
    }
}