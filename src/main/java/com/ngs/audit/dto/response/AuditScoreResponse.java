package com.ngs.audit.dto.response;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class AuditScoreResponse {
    private Long auditId;
    private BigDecimal totalScore;
    private BigDecimal maxPossibleScore;
    private int answerCount;
}
