package com.ngs.audit.service;

import com.ngs.audit.dto.response.StreamResponse;

import java.util.List;

public interface StreamService {
    List<StreamResponse> getStreamsBySubsectionId(Long subsectionId);
    List<StreamResponse> getAllStreams();
    StreamResponse getStreamById(Long id);
}
