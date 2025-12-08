package com.example.AIMath.modules.submission.service;

import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionUpdateRequest;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.service.QuestionService;
import com.example.AIMath.modules.submission.dto.request.SubmissionCreationRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.entity.Submission;
import com.example.AIMath.modules.submission.mapper.SubmissionMapper;
import com.example.AIMath.modules.submission.repository.SubmissionRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SubmissionService {
    SubmissionRepository submissionRepository;
    SubmissionMapper submissionMapper;
    LessonService lessonService;
    ChapterService chapterService;
    QuestionService questionService;
    AssignmentQuestionMapper assignmentQuestionMapper;
    @Transactional
    public SubmissionResponse createAssignment(SubmissionCreationRequest request){
        Submission submission = submissionMapper.toAssignmentEntity(request);
        assignmentLinkToParent(submission,request);

        request.getAssignmentQuestions().forEach(assignmentQuestionRequest -> {
            Question question = questionService.getQuestionOrThrow(assignmentQuestionRequest.getQuestionId());
            AssignmentQuestion assignmentQuestion = assignmentQuestionMapper.toAssignmentQuestionEntity(assignmentQuestionRequest);
            assignmentQuestion.setQuestion(question);
            submission.addAssignmentQuestion(assignmentQuestion);
        });

        return submissionMapper.toAssignmentResponse(submissionRepository.save(submission));
    }

    @Transactional
    public SubmissionResponse updateAssignment(AssignmentUpdateRequest request){

        Submission submission = getAssignmentOrThrow(request.getId());
        submissionMapper.updateAssignment(submission,request);
        submission.setUpdatedAt(Instant.now());
        assignmentLinkToParent(submission, submissionMapper.toAssignmentCreationRequest(request));
        updateAssignmentQuestion(submission,request.getAssignmentQuestions());
        return submissionMapper.toAssignmentResponse(submissionRepository.save(submission));
    }

    @Transactional
    public void deleteAssignment(Long id){
        Submission submission = getAssignmentOrThrow(id);
        submissionRepository.delete(submission);
    }

    public Page<SubmissionResponse> getAllAssignments(AssignmentFilterRequest filter, Pageable pageable){
        Specification<Submission> spec = AssignmentSpecs.filterBy(filter);
        Page<Submission> pageResult = submissionRepository.findAll(spec, pageable);
        return pageResult.map(submissionMapper::toAssignmentResponse);
    }

    private void assignmentLinkToParent(Submission submission, SubmissionCreationRequest request) {
        int count=0;
        if(request.getLessonId()!=null)count++;
        if(request.getChapterId()!=null)count++;
        if(request.getGradeId()!=null)count++;
        if(count!=1)
        {
            throw new AppException(ErrorCode.INVALID_ASSIGNMENT_TYPE);
        }
        submission.setLesson(null);
        submission.setChapter(null);
        submission.setGrade(null);
        if(request.getLessonId()!=null){
            submission.setLesson(lessonService.getLessonOrThrow(request.getLessonId()));
        }
        else if(request.getChapterId()!=null){
            submission.setChapter(chapterService.getChapterOrThrow(request.getChapterId()));
        }
        else{
            submission.setGrade(chapterService.getGradeOrThrow(request.getGradeId()));
        }
    }


    private void updateAssignmentQuestion(Submission submission, List<AssignmentQuestionUpdateRequest> requestQuestions){
        Set<Long> requestIds = requestQuestions.stream()
                .map(AssignmentQuestionUpdateRequest::getQuestionId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        Iterator<AssignmentQuestion> iterator = submission.getAssignmentQuestions().iterator();
        while(iterator.hasNext()){
            AssignmentQuestion existing = iterator.next();
            if(!requestIds.contains(existing.getQuestion().getId())){
                existing.setAssignment(null);
                iterator.remove();
            }
        }
        requestQuestions.forEach(requestQuestion -> {
            AssignmentQuestion existing = submission.getAssignmentQuestions().stream()
                    .filter(aq->aq.getQuestion().getId().equals(requestQuestion.getQuestionId()))
                    .findFirst()
                    .orElse(null);
            if(existing!=null){
                assignmentQuestionMapper.updateAssignmentQuestion(existing, requestQuestion);
            }
            else{
                Question question = questionService.getQuestionOrThrow(requestQuestion.getQuestionId());
                AssignmentQuestion assignmentQuestion = assignmentQuestionMapper.toAssignmentQuestionEntity(requestQuestion);
                assignmentQuestion.setQuestion(question);
                submission.addAssignmentQuestion(assignmentQuestion);
            }
        });
    }

    public List<SubmissionResponse> getAssignmentByLessonId(Long id){
        return submissionRepository.findByLessonId(id)
                .stream()
                .map(submissionMapper::toAssignmentResponse)
                .toList();
    }
    public List<SubmissionResponse> getAssignmentByChapterId(Long id){
        return submissionRepository.findByChapterId(id)
                .stream()
                .map(submissionMapper::toAssignmentResponse)
                .toList();
    }
    public List<SubmissionResponse> getAssignmentByGradeId(Long id){
        return submissionRepository.findByGradeId(id)
                .stream()
                .map(submissionMapper::toAssignmentResponse)
                .toList();
    }
    public SubmissionResponse getAssigmentById(Long id){
        Submission submission = getAssignmentOrThrow(id);
        return submissionMapper.toAssignmentResponse(submission);
    }

    public Submission getAssignmentOrThrow(Long id){
        return submissionRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
