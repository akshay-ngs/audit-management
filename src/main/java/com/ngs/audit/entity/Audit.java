package com.ngs.audit.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "audits")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Audit {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false)
    private Organization organization;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assessment_type_id", nullable = false)
    private AssessmentType assessmentType;
    
    @Column(name = "team", nullable = false)
    private String team;
    
    @Column(name = "interview_date", nullable = false)
    private LocalDate interviewDate;
    
    @Column(name = "team_lead", nullable = false)
    private String teamLead;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "audit_status", length = 50)
    private AuditStatus auditStatus = AuditStatus.DRAFT;
    
    @Column(name = "total_score", precision = 8, scale = 2)
    private BigDecimal totalScore = BigDecimal.ZERO;
    
    @Column(name = "max_possible_score", precision = 8, scale = 2)
    private BigDecimal maxPossibleScore = BigDecimal.ZERO;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;
    
    // Relationships
    @OneToMany(mappedBy = "audit", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AuditContributor> auditContributors;
    
    @OneToMany(mappedBy = "audit", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AuditAnswer> auditAnswers;
    
    // Enum for audit status
    public enum AuditStatus {
        DRAFT, IN_PROGRESS, COMPLETED, SUBMITTED
    }
}
