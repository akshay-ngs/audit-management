package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.response.SubsectionResponse;
import com.ngs.audit.entity.Subsection;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.SubsectionRepository;
import com.ngs.audit.service.SubsectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubsectionServiceImpl implements SubsectionService {
    
    private final SubsectionRepository subsectionRepository;

    public SubsectionServiceImpl(SubsectionRepository subsectionRepository) {
        this.subsectionRepository = subsectionRepository;
    }

    @Override
    public List<SubsectionResponse> getSubsectionsBySectionId(Long sectionId) {
        List<Subsection> subsections = subsectionRepository.findBySectionId(sectionId);
        return subsections.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<SubsectionResponse> getAllSubsections() {
        List<Subsection> subsections = subsectionRepository.findAll();
        return subsections.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public SubsectionResponse getSubsectionById(Long id) {
        Subsection subsection = subsectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subsection not found with ID: " + id));
        return mapToResponse(subsection);
    }
    
    private SubsectionResponse mapToResponse(Subsection subsection) {
        SubsectionResponse response = new SubsectionResponse();
        response.setId(subsection.getId());
        response.setSectionId(subsection.getSection().getId());
        response.setSectionName(subsection.getSection().getSectionName());
        response.setSubsectionName(subsection.getSubsectionName());
        response.setSubsectionDescription(subsection.getSubsectionDescription());
        response.setCreatedAt(subsection.getCreatedAt());
        response.setIsActive(subsection.getIsActive());
        return response;
    }
}
