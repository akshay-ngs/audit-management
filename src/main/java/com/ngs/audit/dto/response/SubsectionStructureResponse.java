package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class SubsectionStructureResponse {
    private Long subsectionId;
    private String subsectionName;
    private String subsectionDescription;
    private LocalDateTime createdAt;
    private Boolean isActive;
    private List<StreamStructureResponse> streams;
}
