package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SubsectionResponse {
    private Long id;
    private Long sectionId;
    private String sectionName;
    private String subsectionName;
    private String subsectionDescription;
    private LocalDateTime createdAt;
    private Boolean isActive;
}
