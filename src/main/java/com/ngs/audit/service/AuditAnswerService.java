package com.ngs.audit.service;

import com.ngs.audit.dto.request.AuditAnswerRequest;
import com.ngs.audit.dto.response.AuditAnswerResponse;
import java.util.List;

public interface AuditAnswerService {
    AuditAnswerResponse saveAuditAnswer(AuditAnswerRequest request);
    List<AuditAnswerResponse> getAnswersByAudit(Long auditId);

    // Bulk answer submit method
    List<AuditAnswerResponse> saveAllAnswers(Long auditId, List<AuditAnswerRequest> requests);
}
