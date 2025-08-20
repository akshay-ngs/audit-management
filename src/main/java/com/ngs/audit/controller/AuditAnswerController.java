package com.ngs.audit.controller;

import com.ngs.audit.dto.request.AuditAnswerRequest;
import com.ngs.audit.dto.response.AuditAnswerResponse;
import com.ngs.audit.service.AuditAnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/audits")
@RequiredArgsConstructor
public class AuditAnswerController {

    private final AuditAnswerService auditAnswerService;

    // Individual answer save
    @PostMapping("/{auditId}/answers")
    public ResponseEntity<AuditAnswerResponse> saveAuditAnswer(
            @PathVariable Long auditId, @RequestBody AuditAnswerRequest request) {
        request.setAuditId(auditId);
        AuditAnswerResponse response = auditAnswerService.saveAuditAnswer(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // NEW: Bulk submit API
    @PostMapping("/{auditId}/submit")
    public ResponseEntity<List<AuditAnswerResponse>> submitAllAnswers(
            @PathVariable Long auditId,
            @RequestBody List<AuditAnswerRequest> answers) {
        // Set auditId for each request
        answers.forEach(answer -> answer.setAuditId(auditId));

        List<AuditAnswerResponse> savedAnswers = auditAnswerService.saveAllAnswers(auditId, answers);
        return new ResponseEntity<>(savedAnswers, HttpStatus.CREATED);
    }

    @GetMapping("/{auditId}/answers")
    public ResponseEntity<List<AuditAnswerResponse>> getAnswersForAudit(@PathVariable Long auditId) {
        return ResponseEntity.ok(auditAnswerService.getAnswersByAudit(auditId));
    }
}
