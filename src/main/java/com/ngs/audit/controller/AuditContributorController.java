package com.ngs.audit.controller;

import com.ngs.audit.dto.request.AuditContributorRequest;
import com.ngs.audit.dto.response.AuditContributorResponse;
import com.ngs.audit.service.AuditContributorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AuditContributorController {

    private final AuditContributorService service;

    @PostMapping("/audits/{auditId}/contributors")
    public ResponseEntity<AuditContributorResponse> addContributor(
            @PathVariable Long auditId,
            @RequestBody AuditContributorRequest req) {
        req.setAuditId(auditId);
        AuditContributorResponse resp = service.addContributor(req);
        return new ResponseEntity<>(resp, HttpStatus.CREATED);
    }

    @GetMapping("/audits/{auditId}/contributors")
    public ResponseEntity<List<AuditContributorResponse>> getContributorsByAudit(
            @PathVariable Long auditId) {
        return ResponseEntity.ok(service.getContributorsByAudit(auditId));
    }

    @GetMapping("/contributors/{id}")
    public ResponseEntity<AuditContributorResponse> getContributor(@PathVariable Long id) {
        return ResponseEntity.ok(service.getContributor(id));
    }

    @PutMapping("/contributors/{id}")
    public ResponseEntity<AuditContributorResponse> updateContributor(
            @PathVariable Long id, @RequestBody AuditContributorRequest req) {
        return ResponseEntity.ok(service.updateContributor(id, req));
    }

    @DeleteMapping("/contributors/{id}")
    public ResponseEntity<Void> deleteContributor(@PathVariable Long id) {
        service.deleteContributor(id);
        return ResponseEntity.noContent().build();
    }
}
