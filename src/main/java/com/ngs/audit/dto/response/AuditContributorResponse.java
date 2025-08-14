package com.ngs.audit.dto.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class AuditContributorResponse {
    private Long id;
    private Long auditId;
    private String contributorName;
    private String contributorEmail;
    private String role;
    private LocalDateTime createdAt;
}
