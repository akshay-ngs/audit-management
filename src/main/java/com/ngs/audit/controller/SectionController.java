package com.ngs.audit.controller;

import com.ngs.audit.dto.request.SectionRequest;
import com.ngs.audit.dto.response.SectionResponse;
import com.ngs.audit.service.SectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SectionController {
    
    private final SectionService sectionService;
    
    @PostMapping("/assessment-types/{assessmentTypeId}/sections")
    public ResponseEntity<SectionResponse> createSection(
            @PathVariable Long assessmentTypeId,
            @RequestBody SectionRequest request) {
        SectionResponse response = sectionService.createSection(assessmentTypeId, request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @GetMapping("/assessment-types/{assessmentTypeId}/sections")
    public ResponseEntity<Page<SectionResponse>> getSectionsByAssessmentType(
            @PathVariable Long assessmentTypeId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "sectionName,asc") String[] sort) {
        
        Sort sortObj = Sort.by(sort[0]);
        sortObj = sort.length > 1 && sort[1].equalsIgnoreCase("desc") 
                ? sortObj.descending() : sortObj.ascending();
        
        Pageable pageable = PageRequest.of(page, size, sortObj);
        Page<SectionResponse> responses = sectionService.getSectionsByAssessmentType(assessmentTypeId, pageable);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/assessment-types/{assessmentTypeId}/sections/active")
    public ResponseEntity<List<SectionResponse>> getActiveSectionsByAssessmentType(
            @PathVariable Long assessmentTypeId) {
        List<SectionResponse> responses = sectionService.getActiveSectionsByAssessmentType(assessmentTypeId);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/sections/{id}")
    public ResponseEntity<SectionResponse> getSectionById(@PathVariable Long id) {
        SectionResponse response = sectionService.getSectionById(id);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/sections/{id}")
    public ResponseEntity<SectionResponse> updateSection(
            @PathVariable Long id,
            @RequestBody SectionRequest request) {
        SectionResponse response = sectionService.updateSection(id, request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/sections/{id}")
    public ResponseEntity<Void> deleteSection(@PathVariable Long id) {
        sectionService.deleteSection(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/sections")
    public ResponseEntity<Page<SectionResponse>> getAllSections(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "sectionName,asc") String[] sort) {

        Sort sortObj = Sort.by(sort[0]);
        sortObj = sort.length > 1 && sort[1].equalsIgnoreCase("desc")
                ? sortObj.descending() : sortObj.ascending();

        Pageable pageable = PageRequest.of(page, size, sortObj);
        Page<SectionResponse> responses = sectionService.getAllSections(pageable);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/sections/active")
    public ResponseEntity<List<SectionResponse>> getAllActiveSections() {
        List<SectionResponse> responses = sectionService.getAllActiveSections();
        return ResponseEntity.ok(responses);
    }
}
