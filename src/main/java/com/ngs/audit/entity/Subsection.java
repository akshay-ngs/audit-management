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
@Table(name = "subsections")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subsection {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id", nullable = false)
    private Section section;
    
    @Column(name = "subsection_name", nullable = false)
    private String subsectionName;
    
    @Column(name = "subsection_description", columnDefinition = "TEXT")
    private String subsectionDescription;
    
    @Column(name = "sequence_order")
    private Integer sequenceOrder = 1;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "is_active")
    private Boolean isActive = true;
    
    // Relationships
    @OneToMany(mappedBy = "subsection", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Stream> streams;
}
