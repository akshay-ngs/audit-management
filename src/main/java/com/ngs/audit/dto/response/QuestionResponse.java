package com.ngs.audit.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class QuestionResponse {
    private Long id;
    private Long streamId;
    private String streamName;
    private String questionText;
    private String info;
    private BigDecimal maxMarks;
    private String level;
    private LocalDateTime createdAt;
    private Boolean isActive;
}
