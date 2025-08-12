package com.ngs.audit.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class QuestionOptionResponse {
    private Long id;
    private Long questionId;
    private String questionText;
    private String optionText;
    private BigDecimal optionMarks;
    private Integer sequenceOrder;
}
