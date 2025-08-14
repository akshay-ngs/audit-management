package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SectionStructureResponse {
    private Long sectionId;
    private String sectionName;
    private String sectionDescription;
    private LocalDateTime createdAt;
    private Boolean isActive;
    private List<SubsectionStructureResponse> subsections;
}
