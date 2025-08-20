package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.request.AuditContributorRequest;
import com.ngs.audit.dto.response.AuditContributorResponse;
import com.ngs.audit.entity.Audit;
import com.ngs.audit.entity.AuditContributor;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.AuditContributorRepository;
import com.ngs.audit.repository.AuditRepository;
import com.ngs.audit.service.AuditContributorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditContributorServiceImpl implements AuditContributorService {

    private final AuditContributorRepository contributorRepo;
    private final AuditRepository auditRepo;

    @Override
    public AuditContributorResponse addContributor(AuditContributorRequest req) {
        Audit audit = auditRepo.findById(req.getAuditId())
                .orElseThrow(() -> new ResourceNotFoundException("Audit not found"));
        AuditContributor contributor = new AuditContributor();
//        contributor.setAudit(audit);
        contributor.setContributorName(req.getContributorName());
        contributor.setContributorEmail(req.getContributorEmail());
        if (req.getRole() != null) {
            contributor.setRole(AuditContributor.ContributorRole.valueOf(req.getRole()));
        }
        AuditContributor saved = contributorRepo.save(contributor);
        return mapToResponse(saved);
    }

    @Override
    public List<AuditContributorResponse> getContributorsByAudit(Long auditId) {
        List<AuditContributor> contributors = null; //contributorRepo.findByAuditId(auditId);
        return contributors.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public AuditContributorResponse getContributor(Long id) {
        AuditContributor contributor = contributorRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contributor not found"));
        return mapToResponse(contributor);
    }

    @Override
    public AuditContributorResponse updateContributor(Long id, AuditContributorRequest req) {
        AuditContributor contributor = contributorRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contributor not found"));
        if (req.getContributorName() != null) contributor.setContributorName(req.getContributorName());
        if (req.getContributorEmail() != null) contributor.setContributorEmail(req.getContributorEmail());
        if (req.getRole() != null) contributor.setRole(AuditContributor.ContributorRole.valueOf(req.getRole()));
        AuditContributor saved = contributorRepo.save(contributor);
        return mapToResponse(saved);
    }

    @Override
    public void deleteContributor(Long id) {
        AuditContributor contributor = contributorRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contributor not found"));
        contributorRepo.delete(contributor);
    }

    private AuditContributorResponse mapToResponse(AuditContributor c) {
        AuditContributorResponse resp = new AuditContributorResponse();
        resp.setId(c.getId());
//        resp.setAuditId(c.getAudit().getId());
        resp.setContributorName(c.getContributorName());
        resp.setContributorEmail(c.getContributorEmail());
        resp.setRole(c.getRole() != null ? c.getRole().name() : null);
        resp.setCreatedAt(c.getCreatedAt());
        return resp;
    }
}
