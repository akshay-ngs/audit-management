package com.ngs.audit.dto.request;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AuditCreateRequest {
    private Long organizationId;
    private Long assessmentTypeId;
    private String team;
    private String teamLead;
    private LocalDate interviewDate;
    private String contributors;
}
