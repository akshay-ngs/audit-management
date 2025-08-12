package com.ngs.audit.controller;

import com.ngs.audit.dto.response.StreamResponse;
import com.ngs.audit.service.StreamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class StreamController {
    
    private final StreamService streamService;
    
    @GetMapping("/subsections/{subsectionId}/streams")
    public ResponseEntity<List<StreamResponse>> getStreamsBySubsectionId(@PathVariable Long subsectionId) {
        List<StreamResponse> responses = streamService.getStreamsBySubsectionId(subsectionId);
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/streams")
    public ResponseEntity<List<StreamResponse>> getAllStreams() {
        List<StreamResponse> responses = streamService.getAllStreams();
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/streams/{id}")
    public ResponseEntity<StreamResponse> getStreamById(@PathVariable Long id) {
        StreamResponse response = streamService.getStreamById(id);
        return ResponseEntity.ok(response);
    }
}
