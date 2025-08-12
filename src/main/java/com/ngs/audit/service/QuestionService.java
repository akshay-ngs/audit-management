package com.ngs.audit.service;

import com.ngs.audit.dto.response.QuestionResponse;

import java.util.List;

public interface QuestionService {
    List<QuestionResponse> getQuestionsByStreamId(Long streamId);
    List<QuestionResponse> getAllQuestions();
    List<QuestionResponse> getQuestionsByLevel(String level);
    List<QuestionResponse> getQuestionsByStreamAndLevel(Long streamId, String level);
    QuestionResponse getQuestionById(Long id);
    List<String> getAllLevels();
}
