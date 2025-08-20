package com.ngs.audit.dto.response;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class AuditResponse {
    private Long id;
    private Long organizationId;
    private String organizationName;
    private Long assessmentTypeId;
    private String assessmentTypeName;
    private String team;
    private String teamLead;
    private String contributors;
    private LocalDate interviewDate;
    private String auditStatus;
    private BigDecimal totalScore;
    private BigDecimal maxPossibleScore;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime submittedAt;
}
