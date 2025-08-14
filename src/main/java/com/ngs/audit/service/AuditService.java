package com.ngs.audit.service;

import com.ngs.audit.dto.request.AuditCreateRequest;
import com.ngs.audit.dto.response.AuditResponse;
import com.ngs.audit.dto.response.AuditScoreResponse;

import java.util.List;

public interface AuditService {
    AuditResponse createAudit(AuditCreateRequest request);
    AuditResponse getAuditById(Long id);
    List<AuditResponse> getAuditsByOrganization(Long organizationId);
    AuditScoreResponse getAuditScore(Long auditId);
}
