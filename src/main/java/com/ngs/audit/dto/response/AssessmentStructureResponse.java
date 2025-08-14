package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class AssessmentStructureResponse {
    private Long assessmentTypeId;
    private String typeName;
    private String description;
    private LocalDateTime createdAt;
    private Boolean isActive;
    private List<SectionStructureResponse> sections;
}
