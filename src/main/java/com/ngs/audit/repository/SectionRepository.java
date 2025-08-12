package com.ngs.audit.repository;

import com.ngs.audit.entity.Section;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SectionRepository extends JpaRepository<Section, Long> {
    Page<Section> findByAssessmentTypeIdAndIsActiveTrue(Long assessmentTypeId, Pageable pageable);
    Page<Section> findByAssessmentTypeId(Long assessmentTypeId, Pageable pageable);
    List<Section> findByAssessmentTypeIdAndIsActiveTrueOrderBySectionName(Long assessmentTypeId);
    boolean existsBySectionNameAndAssessmentTypeId(String sectionName, Long assessmentTypeId);
    Page<Section> findByIsActiveTrue(Pageable pageable);
    List<Section> findByIsActiveTrueOrderBySectionName();
}
