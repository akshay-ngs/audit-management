package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SectionResponse {
    private Long id;
    private Long assessmentTypeId;
    private String assessmentTypeName;
    private String sectionName;
    private String sectionDescription;
    private LocalDateTime createdAt;
    private Boolean isActive;
}
