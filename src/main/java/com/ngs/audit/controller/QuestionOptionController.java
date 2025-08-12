package com.ngs.audit.controller;

import com.ngs.audit.dto.response.QuestionOptionResponse;
import com.ngs.audit.service.QuestionOptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class QuestionOptionController {
    
    private final QuestionOptionService questionOptionService;
    
    @GetMapping("/questions/{questionId}/options")
    public ResponseEntity<List<QuestionOptionResponse>> getOptionsByQuestionId(@PathVariable Long questionId) {
        List<QuestionOptionResponse> responses = questionOptionService.getOptionsByQuestionId(questionId);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/options/{id}")
    public ResponseEntity<QuestionOptionResponse> getOptionById(@PathVariable Long id) {
        QuestionOptionResponse response = questionOptionService.getOptionById(id);
        return ResponseEntity.ok(response);
    }
}
