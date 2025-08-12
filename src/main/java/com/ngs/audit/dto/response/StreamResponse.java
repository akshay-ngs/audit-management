package com.ngs.audit.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StreamResponse {
    private Long id;
    private Long subsectionId;
    private String subsectionName;
    private String streamName;
    private String streamDescription;
    private LocalDateTime createdAt;
    private Boolean isActive;
}
