package com.ngs.audit.service;

import com.ngs.audit.dto.response.SubsectionResponse;

import java.util.List;

public interface SubsectionService {
    List<SubsectionResponse> getSubsectionsBySectionId(Long sectionId);
    List<SubsectionResponse> getAllSubsections();
    SubsectionResponse getSubsectionById(Long id);
}
