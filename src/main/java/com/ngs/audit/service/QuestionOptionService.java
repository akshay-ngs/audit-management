package com.ngs.audit.service;

import com.ngs.audit.dto.response.QuestionOptionResponse;

import java.util.List;

public interface QuestionOptionService {
    List<QuestionOptionResponse> getOptionsByQuestionId(Long questionId);
    QuestionOptionResponse getOptionById(Long id);
}
