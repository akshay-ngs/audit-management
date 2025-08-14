package com.ngs.audit.service;

import com.ngs.audit.dto.request.AuditContributorRequest;
import com.ngs.audit.dto.response.AuditContributorResponse;

import java.util.List;

public interface AuditContributorService {
    AuditContributorResponse addContributor(AuditContributorRequest req);
    List<AuditContributorResponse> getContributorsByAudit(Long auditId);
    AuditContributorResponse getContributor(Long id);
    AuditContributorResponse updateContributor(Long id, AuditContributorRequest req);
    void deleteContributor(Long id);
}
