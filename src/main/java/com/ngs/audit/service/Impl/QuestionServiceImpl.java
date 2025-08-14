package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.response.QuestionResponse;
import com.ngs.audit.entity.Question;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.QuestionRepository;
import com.ngs.audit.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionServiceImpl implements QuestionService {
    
    private final QuestionRepository questionRepository;
    
    @Override
    public List<QuestionResponse> getQuestionsByStreamId(Long streamId) {
        List<Question> questions = questionRepository.findByStreamId(streamId);
        return questions.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<QuestionResponse> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        return questions.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<QuestionResponse> getQuestionsByLevel(String level) {
        List<Question> questions = questionRepository.findByLevel(level);
        return questions.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<QuestionResponse> getQuestionsByStreamAndLevel(Long streamId, String level) {
        List<Question> questions = questionRepository.findByStreamIdAndLevel(streamId, level);
        return questions.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public QuestionResponse getQuestionById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with ID: " + id));
        return mapToResponse(question);
    }
    
    @Override
    public List<String> getAllLevels() {
        return questionRepository.findDistinctLevels();
    }
    
    private QuestionResponse mapToResponse(Question question) {
        QuestionResponse response = new QuestionResponse();
        response.setId(question.getId());
        response.setStreamId(question.getStream().getId());
        response.setStreamName(question.getStream().getStreamName());
        response.setQuestionText(question.getQuestionText());
        response.setInfo(question.getInfo());
        response.setMaxMarks(question.getMaxMarks());
        response.setLevel(question.getLevel());
        response.setCreatedAt(question.getCreatedAt());
        response.setIsActive(question.getIsActive());
        return response;
    }
}
