package com.ngs.audit.controller;

import com.ngs.audit.dto.response.SubsectionResponse;
import com.ngs.audit.service.SubsectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class SubsectionController {
    
    private final SubsectionService subsectionService;
    
    @GetMapping("/sections/{sectionId}/subsections")
    public ResponseEntity<List<SubsectionResponse>> getSubsectionsBySectionId(@PathVariable Long sectionId) {
        List<SubsectionResponse> responses = subsectionService.getSubsectionsBySectionId(sectionId);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/subsections")
    public ResponseEntity<List<SubsectionResponse>> getAllSubsections() {
        List<SubsectionResponse> responses = subsectionService.getAllSubsections();
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/subsections/{id}")
    public ResponseEntity<SubsectionResponse> getSubsectionById(@PathVariable Long id) {
        SubsectionResponse response = subsectionService.getSubsectionById(id);
        return ResponseEntity.ok(response);
    }
}
