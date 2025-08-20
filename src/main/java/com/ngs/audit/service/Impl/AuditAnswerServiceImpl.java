package com.ngs.audit.service.Impl;

import com.ngs.audit.dto.request.AuditAnswerRequest;
import com.ngs.audit.dto.response.AuditAnswerResponse;
import com.ngs.audit.entity.*;
import com.ngs.audit.exception.ResourceNotFoundException;
import com.ngs.audit.repository.*;
import com.ngs.audit.service.AuditAnswerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuditAnswerServiceImpl implements AuditAnswerService {

    private final AuditAnswerRepository answerRepository;
    private final AuditRepository auditRepository;
    private final QuestionRepository questionRepository;
    private final AuditContributorRepository contributorRepository;
    private final QuestionOptionRepository optionRepository;

    @Override
    public AuditAnswerResponse saveAuditAnswer(AuditAnswerRequest request) {
        Audit audit = auditRepository.findById(request.getAuditId())
                .orElseThrow(() -> new ResourceNotFoundException("Audit not found"));
        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
        QuestionOption option = null;
        if (request.getSelectedOptionId() != null) {
            option = optionRepository.findById(request.getSelectedOptionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Option not found"));
        }

        AuditAnswer answer = new AuditAnswer();
        answer.setAudit(audit);
        answer.setQuestion(question);
        answer.setSelectedOption(option);
//        answer.setScore(request.getScore());
//        answer.setMaxScore(request.getMaxScore());
        answer.setAnswerText(request.getAnswerText());
        answer.setNotes(request.getNotes());

        AuditAnswer saved = answerRepository.save(answer);
        return mapToResponse(saved);
    }

    @Override
    public List<AuditAnswerResponse> getAnswersByAudit(Long auditId) {
        List<AuditAnswer> answers = answerRepository.findByAuditId(auditId);
        return answers.stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    // Bulk save method
    @Override
    @Transactional
    public List<AuditAnswerResponse> saveAllAnswers(Long auditId, List<AuditAnswerRequest> requests) {
        Audit audit = auditRepository.findById(auditId)
                .orElseThrow(() -> new ResourceNotFoundException("Audit not found"));

        List<AuditAnswer> answersToSave = new ArrayList<>();

        for (AuditAnswerRequest request : requests) {
            Question question = questionRepository.findById(request.getQuestionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Question not found: " + request.getQuestionId()));

            QuestionOption option = null;
            if (request.getSelectedOptionId() != null) {
                option = optionRepository.findById(request.getSelectedOptionId())
                        .orElseThrow(() -> new ResourceNotFoundException("Option not found: " + request.getSelectedOptionId()));
            }

            AuditAnswer answer = new AuditAnswer();
            answer.setAudit(audit);
            answer.setQuestion(question);
            answer.setSelectedOption(option);
            answer.setAnswerText(request.getAnswerText());
            answer.setNotes(request.getNotes());

            answersToSave.add(answer);
        }

        List<AuditAnswer> savedAnswers = answerRepository.saveAll(answersToSave);

        return savedAnswers.stream().map(this::mapToResponse).toList();
    }

    private AuditAnswerResponse mapToResponse(AuditAnswer aa) {
        AuditAnswerResponse resp = new AuditAnswerResponse();
        resp.setId(aa.getId());
        resp.setAuditId(aa.getAudit().getId());
        resp.setQuestionId(aa.getQuestion().getId());
        resp.setSelectedOptionId(aa.getSelectedOption() != null ? aa.getSelectedOption().getId() : null);
//        resp.setScore(aa.getScore());
//        resp.setMaxScore(aa.getMaxScore());
        resp.setAnswerText(aa.getAnswerText());
        resp.setNotes(aa.getNotes());
        resp.setAnsweredAt(aa.getAnsweredAt());
        return resp;
    }
}
