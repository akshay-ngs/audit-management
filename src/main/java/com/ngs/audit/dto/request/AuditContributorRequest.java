package com.ngs.audit.dto.request;

import lombok.Data;

@Data
public class AuditContributorRequest {
    private Long auditId;
    private String contributorName;
    private String contributorEmail;
    private String role; // optional, could default to 'CONTRIBUTOR' if omitted
}
