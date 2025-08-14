package com.ngs.audit.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class AuditAnswerResponse {
    private Long id;
    private Long auditId;
    private Long questionId;
//    private Long contributorId;
    private Long selectedOptionId;
//    private BigDecimal score;
//    private BigDecimal maxScore;
    private String answerText;
    private String notes;
    private LocalDateTime answeredAt;
}
