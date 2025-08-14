package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.request.AssessmentTypeRequest;
import com.ngs.audit.dto.response.*;
import com.ngs.audit.entity.*;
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


    // hierarchical response
    @Override
    public AssessmentStructureResponse getAssessmentStructureById(Long assessmentTypeId) {
        AssessmentType assessmentType = assessmentTypeRepository.findById(assessmentTypeId)
                .orElseThrow(() -> new ResourceNotFoundException("Assessment type not found with ID: " + assessmentTypeId));

        return mapToStructureResponse(assessmentType);
    }

    private AssessmentStructureResponse mapToStructureResponse(AssessmentType assessmentType) {
        AssessmentStructureResponse response = new AssessmentStructureResponse();
        response.setAssessmentTypeId(assessmentType.getId());
        response.setTypeName(assessmentType.getTypeName());
        response.setDescription(assessmentType.getDescription());
        response.setCreatedAt(assessmentType.getCreatedAt());
        response.setIsActive(assessmentType.getIsActive());

        // Map sections with nested data
        List<SectionStructureResponse> sections = assessmentType.getSections().stream()
                .filter(section -> section.getIsActive())
                .map(this::mapSectionToStructure)
                .collect(Collectors.toList());

        response.setSections(sections);
        return response;
    }

    private SectionStructureResponse mapSectionToStructure(Section section) {
        SectionStructureResponse sectionResponse = new SectionStructureResponse();
        sectionResponse.setSectionId(section.getId());
        sectionResponse.setSectionName(section.getSectionName());
        sectionResponse.setSectionDescription(section.getSectionDescription());
        sectionResponse.setCreatedAt(section.getCreatedAt());
        sectionResponse.setIsActive(section.getIsActive());

        // Map subsections with nested data
        List<SubsectionStructureResponse> subsections = section.getSubsections().stream()
                .filter(subsection -> subsection.getIsActive())
                .map(this::mapSubsectionToStructure)
                .collect(Collectors.toList());

        sectionResponse.setSubsections(subsections);
        return sectionResponse;
    }

    private SubsectionStructureResponse mapSubsectionToStructure(Subsection subsection) {
        SubsectionStructureResponse subsectionResponse = new SubsectionStructureResponse();
        subsectionResponse.setSubsectionId(subsection.getId());
        subsectionResponse.setSubsectionName(subsection.getSubsectionName());
        subsectionResponse.setSubsectionDescription(subsection.getSubsectionDescription());
        subsectionResponse.setCreatedAt(subsection.getCreatedAt());
        subsectionResponse.setIsActive(subsection.getIsActive());

        // Map streams with nested data
        List<StreamStructureResponse> streams = subsection.getStreams().stream()
                .filter(stream -> stream.getIsActive())
                .map(this::mapStreamToStructure)
                .collect(Collectors.toList());

        subsectionResponse.setStreams(streams);
        return subsectionResponse;
    }

    private StreamStructureResponse mapStreamToStructure(Stream stream) {
        StreamStructureResponse streamResponse = new StreamStructureResponse();
        streamResponse.setStreamId(stream.getId());
        streamResponse.setStreamName(stream.getStreamName());
        streamResponse.setStreamDescription(stream.getStreamDescription());
        streamResponse.setCreatedAt(stream.getCreatedAt());
        streamResponse.setIsActive(stream.getIsActive());

        // Map questions with nested data (Note: Questions are now directly linked to Stream)
        List<QuestionStructureResponse> questions = stream.getQuestions().stream()
                .filter(question -> question.getIsActive())
                .map(this::mapQuestionToStructure)
                .collect(Collectors.toList());

        streamResponse.setQuestions(questions);
        return streamResponse;
    }

    private QuestionStructureResponse mapQuestionToStructure(Question question) {
        QuestionStructureResponse questionResponse = new QuestionStructureResponse();
        questionResponse.setQuestionId(question.getId());
        questionResponse.setQuestionText(question.getQuestionText());
        questionResponse.setInfo(question.getInfo());
        questionResponse.setMaxMarks(question.getMaxMarks());
        questionResponse.setLevel(question.getLevel());
        questionResponse.setCreatedAt(question.getCreatedAt());
        questionResponse.setIsActive(question.getIsActive());

        // Map question options
        List<QuestionOptionStructureResponse> options = question.getQuestionOptions().stream()
                .map(this::mapOptionToStructure)
                .sorted((o1, o2) -> o1.getSequenceOrder().compareTo(o2.getSequenceOrder()))
                .collect(Collectors.toList());

        questionResponse.setOptions(options);
        return questionResponse;
    }

    private QuestionOptionStructureResponse mapOptionToStructure(QuestionOption option) {
        QuestionOptionStructureResponse optionResponse = new QuestionOptionStructureResponse();
        optionResponse.setOptionId(option.getId());
        optionResponse.setOptionText(option.getOptionText());
        optionResponse.setOptionMarks(option.getOptionValue());
        optionResponse.setSequenceOrder(option.getSequenceOrder());
        return optionResponse;
    }

}
