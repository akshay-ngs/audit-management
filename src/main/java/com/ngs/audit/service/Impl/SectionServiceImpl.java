package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.request.SectionRequest;
import com.ngs.audit.dto.response.SectionResponse;
import com.ngs.audit.entity.AssessmentType;
import com.ngs.audit.entity.Section;
import com.ngs.audit.exception.DuplicateResourceException;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.AssessmentTypeRepository;
import com.ngs.audit.repository.SectionRepository;
import com.ngs.audit.service.SectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SectionServiceImpl implements SectionService {
    
    private final SectionRepository sectionRepository;
    private final AssessmentTypeRepository assessmentTypeRepository;

    public SectionServiceImpl(SectionRepository sectionRepository, AssessmentTypeRepository assessmentTypeRepository) {
        this.sectionRepository = sectionRepository;
        this.assessmentTypeRepository = assessmentTypeRepository;
    }

    @Override
    public SectionResponse createSection(Long assessmentTypeId, SectionRequest request) {
        AssessmentType assessmentType = assessmentTypeRepository.findById(assessmentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment type not found with ID: " + assessmentTypeId));
        
        if (sectionRepository.existsBySectionNameAndAssessmentTypeId(request.getSectionName(), assessmentTypeId)) {
            throw new DuplicateResourceException("Section with name already exists in this assessment type: " + request.getSectionName());
        }
        
        Section section = new Section();
        section.setAssessmentType(assessmentType);
        section.setSectionName(request.getSectionName());
        section.setSectionDescription(request.getSectionDescription());
        section.setIsActive(true);
        
        Section savedSection = sectionRepository.save(section);
        return mapToResponse(savedSection);
    }
    
    @Override
    public Page<SectionResponse> getSectionsByAssessmentType(Long assessmentTypeId, Pageable pageable) {
        if (!assessmentTypeRepository.existsById(assessmentTypeId)) {
            throw new ResourceNotFoundException("Assessment type not found with ID: " + assessmentTypeId);
        }
        
        return sectionRepository.findByAssessmentTypeIdAndIsActiveTrue(assessmentTypeId, pageable)
                .map(this::mapToResponse);
    }
    
    @Override
    public List<SectionResponse> getActiveSectionsByAssessmentType(Long assessmentTypeId) {
        if (!assessmentTypeRepository.existsById(assessmentTypeId)) {
            throw new ResourceNotFoundException("Assessment type not found with ID: " + assessmentTypeId);
        }
        
        List<Section> sections = sectionRepository.findByAssessmentTypeIdAndIsActiveTrueOrderBySectionName(assessmentTypeId);
        return sections.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public SectionResponse getSectionById(Long id) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + id));
        return mapToResponse(section);
    }
    
    @Override
    public SectionResponse updateSection(Long id, SectionRequest request) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + id));
        
        if (!section.getSectionName().equals(request.getSectionName()) && 
            sectionRepository.existsBySectionNameAndAssessmentTypeId(request.getSectionName(), section.getAssessmentType().getId())) {
            throw new DuplicateResourceException("Section with name already exists in this assessment type: " + request.getSectionName());
        }
        
        section.setSectionName(request.getSectionName());
        section.setSectionDescription(request.getSectionDescription());
        
        Section updatedSection = sectionRepository.save(section);
        return mapToResponse(updatedSection);
    }
    
    @Override
    public void deleteSection(Long id) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section not found with ID: " + id));
        
        // Soft delete by setting isActive to false
        section.setIsActive(false);
        sectionRepository.save(section);
    }

    @Override
    public Page<SectionResponse> getAllSections(Pageable pageable) {
        return sectionRepository.findByIsActiveTrue(pageable)
                .map(this::mapToResponse);
    }

    @Override
    public List<SectionResponse> getAllActiveSections() {
        List<Section> sections = sectionRepository.findByIsActiveTrueOrderBySectionName();
        return sections.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    private SectionResponse mapToResponse(Section section) {
        SectionResponse response = new SectionResponse();
        response.setId(section.getId());
        response.setAssessmentTypeId(section.getAssessmentType().getId());
        response.setAssessmentTypeName(section.getAssessmentType().getTypeName());
        response.setSectionName(section.getSectionName());
        response.setSectionDescription(section.getSectionDescription());
        response.setCreatedAt(section.getCreatedAt());
        response.setIsActive(section.getIsActive());
        return response;
    }
}
