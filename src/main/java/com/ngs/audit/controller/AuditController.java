package com.ngs.audit.controller;

import com.ngs.audit.dto.request.AuditCreateRequest;
import com.ngs.audit.dto.response.AuditResponse;
import com.ngs.audit.dto.response.AuditScoreResponse;
import com.ngs.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audits")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @PostMapping
    public ResponseEntity<AuditResponse> createAudit(@RequestBody AuditCreateRequest request) {
        AuditResponse response = auditService.createAudit(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AuditResponse> getAuditById(@PathVariable Long id) {
        AuditResponse response = auditService.getAuditById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AuditResponse>> getAuditsByOrganization(
            @RequestParam Long organizationId) {
        List<AuditResponse> responses = auditService.getAuditsByOrganization(organizationId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{auditId}/score")
    public ResponseEntity<AuditScoreResponse> getAuditScore(@PathVariable Long auditId) {
        AuditScoreResponse response = auditService.getAuditScore(auditId);
        return ResponseEntity.ok(response);
    }

}
