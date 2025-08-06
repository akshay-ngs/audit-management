package com.ngs.audit.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "question_options")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionOption {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
    
    @Column(name = "option_text", nullable = false, columnDefinition = "TEXT")
    private String optionText;
    
    @Column(name = "option_value", nullable = false, precision = 5, scale = 2)
    private BigDecimal optionValue;
    
    
    @Column(name = "is_correct")
    private Boolean isCorrect = false;
    
    
    @Column(name = "sequence_order")
    private Integer sequenceOrder = 1;
    
    // Relationships
    @OneToMany(mappedBy = "selectedOption", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<AuditAnswer> auditAnswers;
}
