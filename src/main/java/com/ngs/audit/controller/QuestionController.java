package com.ngs.audit.controller;

import com.ngs.audit.dto.response.QuestionResponse;
import com.ngs.audit.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class QuestionController {
    
    private final QuestionService questionService;
    
    @GetMapping("/streams/{streamId}/questions")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByStreamId(
            @PathVariable Long streamId,
            @RequestParam(required = false) String level) {
        
        List<QuestionResponse> responses;
        if (level != null && !level.isEmpty()) {
            responses = questionService.getQuestionsByStreamAndLevel(streamId, level);
        } else {
            responses = questionService.getQuestionsByStreamId(streamId);
        }
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/questions")
    public ResponseEntity<List<QuestionResponse>> getAllQuestions(
            @RequestParam(required = false) String level) {
        
        List<QuestionResponse> responses;
        if (level != null && !level.isEmpty()) {
            responses = questionService.getQuestionsByLevel(level);
        } else {
            responses = questionService.getAllQuestions();
        }
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/questions/{id}")
    public ResponseEntity<QuestionResponse> getQuestionById(@PathVariable Long id) {
        QuestionResponse response = questionService.getQuestionById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/questions/levels")
    public ResponseEntity<List<String>> getAllLevels() {
        List<String> levels = questionService.getAllLevels();
        return ResponseEntity.ok(levels);
    }
}
