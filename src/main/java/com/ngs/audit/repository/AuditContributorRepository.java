package com.ngs.audit.repository;

import com.ngs.audit.entity.AuditContributor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditContributorRepository extends JpaRepository<AuditContributor, Long> {
//    List<AuditContributor> findByAuditId(Long auditId);
}
