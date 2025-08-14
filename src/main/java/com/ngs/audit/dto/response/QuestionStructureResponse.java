package com.ngs.audit.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class QuestionStructureResponse {
    private Long questionId;
    private String questionText;
    private String info;
    private BigDecimal maxMarks;
    private String level;
    private LocalDateTime createdAt;
    private Boolean isActive;
    private List<QuestionOptionStructureResponse> options;
}
