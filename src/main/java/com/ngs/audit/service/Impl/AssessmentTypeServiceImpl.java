package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.request.AssessmentTypeRequest;
import com.ngs.audit.dto.response.AssessmentTypeResponse;
import com.ngs.audit.entity.AssessmentType;
import com.ngs.audit.exception.DuplicateResourceException;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.AssessmentTypeRepository;
import com.ngs.audit.service.AssessmentTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AssessmentTypeServiceImpl implements AssessmentTypeService {
    
    private final AssessmentTypeRepository assessmentTypeRepository;

    public AssessmentTypeServiceImpl(AssessmentTypeRepository assessmentTypeRepository) {
        this.assessmentTypeRepository = assessmentTypeRepository;
    }

    @Override
    public AssessmentTypeResponse createAssessmentType(AssessmentTypeRequest request) {
        if (assessmentTypeRepository.existsByTypeName(request.getTypeName())) {
            throw new DuplicateResourceException("Assessment type with name already exists: " + request.getTypeName());
        }
        
        AssessmentType assessmentType = new AssessmentType();
        assessmentType.setTypeName(request.getTypeName());
        assessmentType.setDescription(request.getDescription());
        assessmentType.setIsActive(true);
        
        AssessmentType savedAssessmentType = assessmentTypeRepository.save(assessmentType);
        return mapToResponse(savedAssessmentType);
    }
    
    @Override
    public List<AssessmentTypeResponse> getAllActiveAssessmentTypes() {
        List<AssessmentType> assessmentTypes = assessmentTypeRepository.findByIsActiveTrueOrderById();
        return assessmentTypes.stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public List<AssessmentTypeResponse> getAllAssessmentTypes() {
        List<AssessmentType> assessmentTypes = assessmentTypeRepository.findAll();
        return assessmentTypes.stream()
                .map(this::mapToResponse)
                .toList();
    }
    
    @Override
    public AssessmentTypeResponse getAssessmentTypeById(Long id) {
        AssessmentType assessmentType = assessmentTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment type not found with ID: " + id));
        return mapToResponse(assessmentType);
    }
    
    @Override
    public AssessmentTypeResponse updateAssessmentType(Long id, AssessmentTypeRequest request) {
        AssessmentType assessmentType = assessmentTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment type not found with ID: " + id));
        
        if (!assessmentType.getTypeName().equals(request.getTypeName()) && 
            assessmentTypeRepository.existsByTypeName(request.getTypeName())) {
            throw new DuplicateResourceException("Assessment type with name already exists: " + request.getTypeName());
        }
        
        assessmentType.setTypeName(request.getTypeName());
        assessmentType.setDescription(request.getDescription());
        
        AssessmentType updatedAssessmentType = assessmentTypeRepository.save(assessmentType);
        return mapToResponse(updatedAssessmentType);
    }
    
    @Override
    public void deleteAssessmentType(Long id) {
        AssessmentType assessmentType = assessmentTypeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment type not found with ID: " + id));
        
        // Soft delete by setting isActive to false
        assessmentType.setIsActive(false);
        assessmentTypeRepository.save(assessmentType);
    }
    
    private AssessmentTypeResponse mapToResponse(AssessmentType assessmentType) {
        AssessmentTypeResponse response = new AssessmentTypeResponse();
        response.setId(assessmentType.getId());
        response.setTypeName(assessmentType.getTypeName());
        response.setDescription(assessmentType.getDescription());
        response.setCreatedAt(assessmentType.getCreatedAt());
        return response;
    }
}
