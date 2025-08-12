package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.response.StreamResponse;
import com.ngs.audit.entity.Stream;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.StreamRepository;
import com.ngs.audit.service.StreamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StreamServiceImpl implements StreamService {
    
    private final StreamRepository streamRepository;
    
    @Override
    public List<StreamResponse> getStreamsBySubsectionId(Long subsectionId) {
        List<Stream> streams = streamRepository.findBySubsectionId(subsectionId);
        return streams.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<StreamResponse> getAllStreams() {
        List<Stream> streams = streamRepository.findAll();
        return streams.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public StreamResponse getStreamById(Long id) {
        Stream stream = streamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Stream not found with ID: " + id));
        return mapToResponse(stream);
    }
    
    private StreamResponse mapToResponse(Stream stream) {
        StreamResponse response = new StreamResponse();
        response.setId(stream.getId());
        response.setSubsectionId(stream.getSubsection().getId());
        response.setSubsectionName(stream.getSubsection().getSubsectionName());
        response.setStreamName(stream.getStreamName());
        response.setStreamDescription(stream.getStreamDescription());
        response.setCreatedAt(stream.getCreatedAt());
        response.setIsActive(stream.getIsActive());
        return response;
    }
}
