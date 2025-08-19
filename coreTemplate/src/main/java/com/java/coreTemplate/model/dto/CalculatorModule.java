package com.java.coreTemplate.model.dto;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "calculator_module")
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class CalculatorModule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    @Column(name = "is_active")
    private boolean isActive;
    
    @Column(name = "description", length = 500)
    private String description;
    
    @Column(name = "version_number")
    private String versionNumber;
    
    @Version
    private Long version;
}