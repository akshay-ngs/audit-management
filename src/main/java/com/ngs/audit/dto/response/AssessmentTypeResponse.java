package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AssessmentTypeResponse {
    private Long id;
    private String typeName;
    private String description;
    private LocalDateTime createdAt;
}
