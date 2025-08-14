package com.ngs.audit.repository;

import com.ngs.audit.entity.Audit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditRepository extends JpaRepository<Audit, Long> {
    List<Audit> findByOrganizationId(Long organizationId);
    List<Audit> findByAssessmentTypeId(Long assessmentTypeId);
}
