package com.ngs.audit.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_answers", 
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"audit_id", "question_id"})
       })
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditAnswer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "audit_id", nullable = false)
    private Audit audit;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "contributor_id", nullable = false)
//    private AuditContributor contributor;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "selected_option_id")
    private QuestionOption selectedOption;


//    @Column(name = "score", nullable = false, precision = 5, scale = 2)
//    private BigDecimal score = BigDecimal.ZERO;

//    @Column(name = "max_score", nullable = false, precision = 5, scale = 2)
//    private BigDecimal maxScore;
    
    @CreationTimestamp
    @Column(name = "answered_at")
    private LocalDateTime answeredAt;
    
    @Column(name = "answer_text", columnDefinition = "TEXT")
    private String answerText;
    
    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;
}
