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
@Table(name = "audit_contributors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditContributor {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
//    @ManyToOne//(fetch = FetchType.LAZY)
//    @JoinColumn(name = "audit_id", nullable = false)
//    private Audit audit;
    
    @Column(name = "contributor_name", nullable = false)
    private String contributorName;
    
    @Column(name = "contributor_email")
    private String contributorEmail;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "role", length = 50)
    private ContributorRole role = ContributorRole.CONTRIBUTOR;
    
    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
//    // Relationships
//    @OneToMany(mappedBy = "contributor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
//    private List<AuditAnswer> auditAnswers;
    
    // Enum for contributor roles
    public enum ContributorRole {
        TEAM_LEAD, CONTRIBUTOR, ASSESSOR
    }
}
