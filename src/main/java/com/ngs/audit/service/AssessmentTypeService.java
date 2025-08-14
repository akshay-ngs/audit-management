package com.ngs.audit.service;

import com.ngs.audit.dto.request.AssessmentTypeRequest;
import com.ngs.audit.dto.response.AssessmentStructureResponse;
import com.ngs.audit.dto.response.AssessmentTypeResponse;

import java.util.List;

public interface AssessmentTypeService {
    AssessmentTypeResponse createAssessmentType(AssessmentTypeRequest request);
    List<AssessmentTypeResponse> getAllActiveAssessmentTypes();
    List<AssessmentTypeResponse> getAllAssessmentTypes();
    AssessmentTypeResponse getAssessmentTypeById(Long id);
    AssessmentTypeResponse updateAssessmentType(Long id, AssessmentTypeRequest request);
    void deleteAssessmentType(Long id);

    AssessmentStructureResponse getAssessmentStructureById(Long assessmentTypeId);

}
