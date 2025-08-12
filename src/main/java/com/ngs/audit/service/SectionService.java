package com.ngs.audit.service;

import com.ngs.audit.dto.request.SectionRequest;
import com.ngs.audit.dto.response.SectionResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface SectionService {
    SectionResponse createSection(Long assessmentTypeId, SectionRequest request);
    Page<SectionResponse> getSectionsByAssessmentType(Long assessmentTypeId, Pageable pageable);
    List<SectionResponse> getActiveSectionsByAssessmentType(Long assessmentTypeId);
    SectionResponse getSectionById(Long id);
    SectionResponse updateSection(Long id, SectionRequest request);
    void deleteSection(Long id);
    Page<SectionResponse> getAllSections(Pageable pageable);
    List<SectionResponse> getAllActiveSections();
}
