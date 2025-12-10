package com.example.AIMath.modules.submission.service;

import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.service.AssignmentService;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.service.QuestionService;
import com.example.AIMath.modules.submission.dto.GradingResult;
import com.example.AIMath.modules.submission.dto.request.SubmissionRequest;
import com.example.AIMath.modules.submission.dto.request.SubmissionStartRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.dto.response.SubmissionStartResponse;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submission.mapper.SubmissionMapper;
import com.example.AIMath.modules.submission.repository.SubmissionRepository;
import com.example.AIMath.modules.submission.service.grading.GradingStrategy;
import com.example.AIMath.modules.submission.service.grading.GradingStrategyFactory;
import com.example.AIMath.modules.submissiondetail.dto.request.SubmissionDetailRequest;
import com.example.AIMath.modules.submissiondetail.entity.SubmissionDetail;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SubmissionService {
    SubmissionRepository submissionRepository;
    SubmissionMapper submissionMapper;
    HelperGetUser helperGetUser;
    AssignmentService assignmentService;
    GradingStrategyFactory gradingStrategyFactory;
    QuestionService questionService;
    public SubmissionStartResponse createStartSubmission(SubmissionStartRequest request){
        Submission submission = submissionMapper.toSubmissionEntity(request);
        UUID userId = helperGetUser.getCurrentUserId();
        submission.setUserId(userId);
        Assignment assignment = assignmentService.getAssignmentOrThrow(request.getAssignmentId());
        submission.setAssignment(assignment);
        return submissionMapper.toSubmissionStartResponse(submissionRepository.save(submission));
    }

    public SubmissionResponse submitAssignment(SubmissionRequest request){
        Submission submission = getSubmissionOrThrow(request.getId());
        if(submission.getSubmittedAt() != null){
            throw new AppException(ErrorCode.SUBMISSION_ALREADY_SUBMITTED);
        }
        validateTimeLimit(submission);
        // List of questionId and points in the assignment in database
        Map<Long,Double> questionPoints = submission.getAssignment().getAssignmentQuestions()
                .stream()
                .collect(Collectors.toMap(
                        aq->aq.getQuestion().getId(),
                        AssignmentQuestion::getPoints
                ));
        double totalScore = 0.0;
        List<SubmissionDetail> allDetailsToSave = new ArrayList<>();

        for (SubmissionDetailRequest answerRequest : request.getSubmissionDetails()) {
            Long questionId = answerRequest.getQuestionId();
            Question question = questionService.getQuestionOrThrow(questionId);
            Double points = questionPoints.get(questionId);

            GradingStrategy strategy = gradingStrategyFactory.getStrategy(question.getQuestionType());
            GradingResult result = strategy.grade(question,answerRequest, points, submission);
            totalScore += result.getScore();
            allDetailsToSave.addAll(result.getDetails());
        }
        submission.setScore(totalScore);
        submission.setSubmittedAt(Instant.now());
        submission.getSubmissionDetails().clear();
        submission.getSubmissionDetails().addAll(allDetailsToSave);
        return submissionMapper.toSubmissionResponse(submissionRepository.save(submission));
    }

    private void validateTimeLimit (Submission submission){
        Integer durationMinutes = submission.getAssignment().getDurationMinutes();
        if(durationMinutes ==null||durationMinutes <= 0 ){
            return;
        }
        Instant deadline = submission.getStartedAt().plus(durationMinutes, ChronoUnit.SECONDS)
                .plusSeconds(60);
        if(Instant.now().isAfter(deadline)) {
            throw new AppException(ErrorCode.SUBMISSION_TIME_EXCEEDED);
        }
    }
    public Submission getSubmissionOrThrow(Long id)
    {
        return submissionRepository.findById(id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
