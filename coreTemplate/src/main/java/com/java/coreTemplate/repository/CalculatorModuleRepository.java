package com.java.coreTemplate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.java.coreTemplate.model.dto.CalculatorModule;

import java.util.List;
import java.util.Optional;

@Repository
public interface CalculatorModuleRepository extends JpaRepository<CalculatorModule, Long> {
    
    // Find by module name using derived query method
    Optional<CalculatorModule> findByModuleName(String moduleName);
    
    // Find by module name ignoring case
    Optional<CalculatorModule> findByModuleNameIgnoreCase(String moduleName);
    
    // Find all active modules
    List<CalculatorModule> findByIsActiveTrue();
    
    // Find modules by category
    List<CalculatorModule> findByCategory(String category);
    
    // Find modules by version greater than or equal to
    List<CalculatorModule> findByVersionGreaterThanEqual(Double version);
    
    // Custom query with JPQL using modern @Param syntax
    @Query("SELECT cm FROM CalculatorModule cm WHERE cm.moduleName LIKE %:keyword% OR cm.description LIKE %:keyword%")
    List<CalculatorModule> searchByKeyword(@Param("keyword") String keyword);
    
    // Find modules with specific tags using JOIN
    @Query("SELECT cm FROM CalculatorModule cm JOIN cm.tags t WHERE t = :tag")
    List<CalculatorModule> findByTag(@Param("tag") String tag);
    
    // Count modules by category
    Long countByCategory(String category);
    
    // Check if module exists by name
    Boolean existsByModuleName(String moduleName);
    
    // Find top N most recent modules
    List<CalculatorModule> findTop5ByOrderByCreatedDateDesc();
    
    // Find modules with pagination support (used with Pageable parameter)
    @Query("SELECT cm FROM CalculatorModule cm WHERE cm.isActive = true")
    List<CalculatorModule> findActiveModules();
    
    // Custom projection with interface-based projection
    @Query("SELECT cm.moduleName as moduleName, cm.version as version FROM CalculatorModule cm WHERE cm.category = :category")
    List<ModuleInfoProjection> findModuleInfoByCategory(@Param("category") String category);
    
    // Native query with modern parameter binding
    @Query(value = "SELECT * FROM calculator_modules WHERE created_date >= CURRENT_DATE - INTERVAL '7' DAY", 
           nativeQuery = true)
    List<CalculatorModule> findRecentModules();
    
    // Update query using @Modifying
    @org.springframework.data.jpa.repository.Modifying
    @Query("UPDATE CalculatorModule cm SET cm.isActive = :active WHERE cm.id = :id")
    int updateActiveStatus(@Param("id") Long id, @Param("active") Boolean active);
    
    // Delete by module name
    void deleteByModuleName(String moduleName);
}

// Interface for projection (can be defined in the same file or separately)
interface ModuleInfoProjection {
    String getModuleName();
    Double getVersion();
}