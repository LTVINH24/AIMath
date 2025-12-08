package com.example.AIMath.modules.submission.service;

import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.service.AssignmentService;
import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionUpdateRequest;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.service.QuestionService;
import com.example.AIMath.modules.submission.dto.request.SubmissionStartRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionStartResponse;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submission.mapper.SubmissionMapper;
import com.example.AIMath.modules.submission.repository.SubmissionRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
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
    LessonService lessonService;
    ChapterService chapterService;
    QuestionService questionService;
    AssignmentQuestionMapper assignmentQuestionMapper;
    public SubmissionStartResponse createStartSubmission(SubmissionStartRequest request){
        Submission submission = submissionMapper.toSubmissionEntity(request);
        UUID userId = helperGetUser.getCurrentUserId();
        submission.setUserId(userId);
        Assignment assignment = assignmentService.getAssignmentOrThrow(request.getAssignmentId());
        submission.setAssignment(assignment);
        return submissionMapper.toSubmissionStartResponse(submissionRepository.save(submission));
    }

    public

//    @Transactional
//    public SubmissionStartResponse updateAssignment(AssignmentUpdateRequest request){
//
//        Submission submission = getAssignmentOrThrow(request.getId());
//        submissionMapper.updateAssignment(submission,request);
//        submission.setUpdatedAt(Instant.now());
//        assignmentLinkToParent(submission, submissionMapper.toAssignmentCreationRequest(request));
//        updateAssignmentQuestion(submission,request.getAssignmentQuestions());
//        return submissionMapper.toAssignmentResponse(submissionRepository.save(submission));
//    }

}
