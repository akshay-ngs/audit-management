package com.ngs.audit.controller;

import com.ngs.audit.dto.request.AssessmentTypeRequest;
import com.ngs.audit.dto.response.AssessmentStructureResponse;
import com.ngs.audit.dto.response.AssessmentTypeResponse;
import com.ngs.audit.service.AssessmentTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/assessment-types")
public class AssessmentTypeController {
    
    private final AssessmentTypeService assessmentTypeService;

    public AssessmentTypeController(AssessmentTypeService assessmentTypeService) {
        this.assessmentTypeService = assessmentTypeService;
    }

    @PostMapping
    public ResponseEntity<AssessmentTypeResponse> createAssessmentType(@RequestBody AssessmentTypeRequest request) {
        AssessmentTypeResponse response = assessmentTypeService.createAssessmentType(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<AssessmentTypeResponse>> getAllActiveAssessmentTypes() {
        List<AssessmentTypeResponse> responses = assessmentTypeService.getAllActiveAssessmentTypes();
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/all")
    public ResponseEntity<List<AssessmentTypeResponse>> getAllAssessmentTypes() {
        List<AssessmentTypeResponse> responses = assessmentTypeService.getAllAssessmentTypes();
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AssessmentTypeResponse> getAssessmentTypeById(@PathVariable Long id) {
        AssessmentTypeResponse response = assessmentTypeService.getAssessmentTypeById(id);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<AssessmentTypeResponse> updateAssessmentType(
            @PathVariable Long id, 
            @RequestBody AssessmentTypeRequest request) {
        AssessmentTypeResponse response = assessmentTypeService.updateAssessmentType(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssessmentType(@PathVariable Long id) {
        assessmentTypeService.deleteAssessmentType(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/structure")
    public ResponseEntity<AssessmentStructureResponse> getAssessmentStructureById(@PathVariable Long id) {
        AssessmentStructureResponse response = assessmentTypeService.getAssessmentStructureById(id);
        return ResponseEntity.ok(response);
    }

}
