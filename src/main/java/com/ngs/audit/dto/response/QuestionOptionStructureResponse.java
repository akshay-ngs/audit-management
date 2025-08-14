package com.ngs.audit.dto.response;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class QuestionOptionStructureResponse {
    private Long optionId;
    private String optionText;
    private BigDecimal optionMarks;
    private Integer sequenceOrder;
}
