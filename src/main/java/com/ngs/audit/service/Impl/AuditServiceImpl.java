package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.request.AuditCreateRequest;
import com.ngs.audit.dto.response.AuditResponse;
import com.ngs.audit.dto.response.AuditScoreResponse;
import com.ngs.audit.entity.*;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.AuditAnswerRepository;
import com.ngs.audit.repository.AuditRepository;
import com.ngs.audit.repository.AssessmentTypeRepository;
import com.ngs.audit.repository.OrganizationRepository;
import com.ngs.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuditServiceImpl implements AuditService {

    private final AuditRepository auditRepository;
    private final OrganizationRepository organizationRepository;
    private final AssessmentTypeRepository assessmentTypeRepository;
    private final AuditAnswerRepository auditAnswerRepository;

    public AuditServiceImpl(AuditRepository auditRepository, OrganizationRepository organizationRepository, AssessmentTypeRepository assessmentTypeRepository, AuditAnswerRepository auditAnswerRepository) {
        this.auditRepository = auditRepository;
        this.organizationRepository = organizationRepository;
        this.assessmentTypeRepository = assessmentTypeRepository;
        this.auditAnswerRepository = auditAnswerRepository;
    }

    @Override
    public AuditResponse createAudit(AuditCreateRequest request) {
        Organization org = organizationRepository.findById(request.getOrganizationId())
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found"));
        AssessmentType assessmentType = assessmentTypeRepository.findById(request.getAssessmentTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("Assessment type not found"));
        Audit audit = new Audit();
        audit.setOrganization(org);
        audit.setAssessmentType(assessmentType);
        audit.setTeam(request.getTeam());
        audit.setTeamLead(request.getTeamLead());
        audit.setInterviewDate(request.getInterviewDate());
        audit.setAuditStatus(Audit.AuditStatus.DRAFT);
        audit.setContributors(request.getContributors());
        Audit saved = auditRepository.save(audit);
        return mapToResponse(saved);
    }

    @Override
    public AuditResponse getAuditById(Long id) {
        Audit audit = auditRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Audit not found"));
        return mapToResponse(audit);
    }

    @Override
    public List<AuditResponse> getAuditsByOrganization(Long organizationId) {
        List<Audit> audits = auditRepository.findByOrganizationId(organizationId);
        return audits.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public AuditScoreResponse getAuditScore(Long auditId) {
        // Get all answers for this audit (assuming only one per q/audit)
        BigDecimal maxPossibleScore = auditAnswerRepository.findMaxPossibleScoreByAuditId(auditId);
        List<AuditAnswer> answers = auditAnswerRepository.findByAuditId(auditId);

        BigDecimal totalScore = answers.stream()
                .map(aa -> aa.getSelectedOption() != null ? aa.getSelectedOption().getOptionValue() : BigDecimal.ZERO)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        AuditScoreResponse resp = new AuditScoreResponse();
        resp.setAuditId(auditId);
        resp.setTotalScore(totalScore);
        resp.setMaxPossibleScore(maxPossibleScore);
        resp.setAnswerCount(answers.size());
        return resp;
    }


    private AuditResponse mapToResponse(Audit audit) {
        AuditResponse resp = new AuditResponse();
        resp.setId(audit.getId());
        resp.setOrganizationId(audit.getOrganization().getId());
        resp.setOrganizationName(audit.getOrganization().getOrganizationName());
        resp.setAssessmentTypeId(audit.getAssessmentType().getId());
        resp.setAssessmentTypeName(audit.getAssessmentType().getTypeName());
        resp.setTeam(audit.getTeam());
        resp.setTeamLead(audit.getTeamLead());
        resp.setInterviewDate(audit.getInterviewDate());
        resp.setContributors(audit.getContributors());
        resp.setAuditStatus(audit.getAuditStatus().toString());
        resp.setTotalScore(audit.getTotalScore());
        resp.setMaxPossibleScore(audit.getMaxPossibleScore());
        resp.setCreatedAt(audit.getCreatedAt());
        resp.setUpdatedAt(audit.getUpdatedAt());
        resp.setSubmittedAt(audit.getSubmittedAt());
        return resp;
    }
}
