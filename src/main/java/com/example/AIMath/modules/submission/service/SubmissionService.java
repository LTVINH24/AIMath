package com.example.AIMath.modules.submission.service;

import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.service.AssignmentService;
import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.service.QuestionService;
import com.example.AIMath.modules.submission.dto.request.SubmissionRequest;
import com.example.AIMath.modules.submission.dto.request.SubmissionStartRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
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
import org.springframework.stereotype.Service;

import java.util.*;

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

    public SubmissionResponse submitAssignment(SubmissionRequest request){
        Submission submission = getSubmissionOrThrow(request.getId());
        if(submission.getSubmittedAt() != null){
            throw new AppException(ErrorCode.SUBMISSION_ALREADY_SUBMITTED);
        }


    }

    public Submission getSubmissionOrThrow(Long id)
    {
        return submissionRepository.findById(id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
