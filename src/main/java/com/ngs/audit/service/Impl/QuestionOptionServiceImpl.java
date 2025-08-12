package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.response.QuestionOptionResponse;
import com.ngs.audit.entity.QuestionOption;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.QuestionOptionRepository;
import com.ngs.audit.service.QuestionOptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionOptionServiceImpl implements QuestionOptionService {
    
    private final QuestionOptionRepository questionOptionRepository;
    
    @Override
    public List<QuestionOptionResponse> getOptionsByQuestionId(Long questionId) {
        List<QuestionOption> options = questionOptionRepository.findByQuestionIdOrderBySequenceOrder(questionId);
        return options.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    @Override
    public QuestionOptionResponse getOptionById(Long id) {
        QuestionOption option = questionOptionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question option not found with ID: " + id));
        return mapToResponse(option);
    }
    
    private QuestionOptionResponse mapToResponse(QuestionOption option) {
        QuestionOptionResponse response = new QuestionOptionResponse();
        response.setId(option.getId());
        response.setQuestionId(option.getQuestion().getId());
        response.setQuestionText(option.getQuestion().getQuestionText());
        response.setOptionText(option.getOptionText());
        response.setOptionMarks(option.getOptionValue()); // Note: Using optionValue from your entity
        response.setSequenceOrder(option.getSequenceOrder());
        return response;
    }
}
