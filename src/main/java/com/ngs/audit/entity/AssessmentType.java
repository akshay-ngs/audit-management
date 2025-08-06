package com.ngs.audit.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "assessment_types")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssessmentType {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "type_name", unique = true, nullable = false, length = 100)
    private String typeName;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // Relationships
    @OneToMany(mappedBy = "assessmentType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Section> sections;
    
    @OneToMany(mappedBy = "assessmentType", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Audit> audits;
}
