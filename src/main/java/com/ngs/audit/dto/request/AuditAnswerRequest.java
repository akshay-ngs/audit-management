package com.ngs.audit.dto.request;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class AuditAnswerRequest {
    private Long auditId;
    private Long questionId;
//    private Long contributorId;
    private Long selectedOptionId; // For MCQ
    private String answerText;     // For text questions
    private String notes;
//    private BigDecimal score;
//    private BigDecimal maxScore;
}
