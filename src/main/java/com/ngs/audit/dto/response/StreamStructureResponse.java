package com.ngs.audit.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class StreamStructureResponse {
    private Long streamId;
    private String streamName;
    private String streamDescription;
    private LocalDateTime createdAt;
    private Boolean isActive;
    private List<QuestionStructureResponse> questions;
}
