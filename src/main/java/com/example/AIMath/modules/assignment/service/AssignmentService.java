package com.example.AIMath.modules.assignment.service;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentFilterRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUserFilterRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.enums.AssignmentType;
import com.example.AIMath.modules.assignment.mapper.AssignmentMapper;
import com.example.AIMath.modules.assignment.repository.AssignmentRepository;
import com.example.AIMath.modules.assignment.repository.AssignmentSpecs;
import com.example.AIMath.modules.assignmentquestion.dto.request.AssignmentQuestionUpdateRequest;
import com.example.AIMath.modules.assignmentquestion.entity.AssignmentQuestion;
import com.example.AIMath.modules.assignmentquestion.mapper.AssignmentQuestionMapper;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.service.QuestionService;
import com.example.AIMath.modules.user.entity.User;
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
public class AssignmentService {
    AssignmentRepository assignmentRepository;
    AssignmentMapper assignmentMapper;
    LessonService lessonService;
    ChapterService chapterService;
    QuestionService questionService;
    AssignmentQuestionMapper assignmentQuestionMapper;
    HelperGetUser helperGetUser;
    @Transactional
    public AssignmentResponse createAssignment(AssignmentCreationRequest request){
        Assignment assignment = assignmentMapper.toAssignmentEntity(request);
        assignmentLinkToParent(assignment,request);

        request.getAssignmentQuestions().forEach(assignmentQuestionRequest -> {
            Question question = questionService.getQuestionOrThrow(assignmentQuestionRequest.getQuestionId());
            AssignmentQuestion assignmentQuestion = assignmentQuestionMapper.toAssignmentQuestionEntity(assignmentQuestionRequest);
            assignmentQuestion.setQuestion(question);
            assignment.addAssignmentQuestion(assignmentQuestion);
        });

        return assignmentMapper.toAssignmentResponse(assignmentRepository.save(assignment));
    }

    @Transactional
    public AssignmentResponse updateAssignment(AssignmentUpdateRequest request){

        Assignment assignment = getAssignmentOrThrow(request.getId());
        assignmentMapper.updateAssignment(assignment,request);
        assignment.setUpdatedAt(Instant.now());
        assignmentLinkToParent(assignment,assignmentMapper.toAssignmentCreationRequest(request));
        updateAssignmentQuestion(assignment,request.getAssignmentQuestions());
        return assignmentMapper.toAssignmentResponse(assignmentRepository.save(assignment));
    }

    @Transactional
    public void deleteAssignment(Long id){
        Assignment assignment = getAssignmentOrThrow(id);
        assignmentRepository.delete(assignment);
    }

    public Page<AssignmentResponse> getAllAssignments(AssignmentFilterRequest filter, Pageable pageable){
        Specification<Assignment> spec = AssignmentSpecs.filterBy(filter);
        Page<Assignment> pageResult = assignmentRepository.findAll(spec, pageable);
        return pageResult.map(assignmentMapper::toAssignmentResponse);
    }

    public List<AssignmentResponse> getAllAssignmentsForUser(AssignmentUserFilterRequest filter){
        User currentUser = helperGetUser.getCurrentUser();
        if(filter.getAssignmentType()!=null && filter.getAssignmentType()== AssignmentType.AI_PRACTICE)
        {
            return assignmentRepository.findByOwnerId(currentUser.getId()).stream().
                    map(assignmentMapper::toAssignmentResponse).toList();
        }
        AssignmentFilterRequest baseFilter = AssignmentFilterRequest.builder().
                gradeId(currentUser.getGrade()).
                lessonId(filter.getLessonId()).
                chapterId(filter.getChapterId()).
                assignmentType(filter.getAssignmentType()).
                build();
        Specification<Assignment> spec = AssignmentSpecs.filterBy(baseFilter);
        List<Assignment> assignments = assignmentRepository.findAll(spec);
        if(filter.getAssignmentType()==null)
        {
            List<Assignment> aiAssignments = assignmentRepository.findByOwnerId(currentUser.getId());
            assignments.addAll(aiAssignments);
        }
        return assignments.stream()
                .map(assignmentMapper::toAssignmentResponse)
                .toList();
    }

    private void assignmentLinkToParent(Assignment assignment,AssignmentCreationRequest request) {
        int count=0;
        if(request.getLessonId()!=null)count++;
        if(request.getChapterId()!=null)count++;
        if(request.getGradeId()!=null)count++;
        if(count!=1)
        {
            throw new AppException(ErrorCode.INVALID_ASSIGNMENT_TYPE);
        }
        assignment.setLesson(null);
        assignment.setChapter(null);
        assignment.setGrade(null);
        if(request.getLessonId()!=null){
            assignment.setLesson(lessonService.getLessonOrThrow(request.getLessonId()));
        }
        else if(request.getChapterId()!=null){
            assignment.setChapter(chapterService.getChapterOrThrow(request.getChapterId()));
        }
        else{
            assignment.setGrade(chapterService.getGradeOrThrow(request.getGradeId()));
        }
    }


    private void updateAssignmentQuestion(Assignment assignment, List<AssignmentQuestionUpdateRequest> requestQuestions){
        Set<Long> requestIds = requestQuestions.stream()
                .map(AssignmentQuestionUpdateRequest::getQuestionId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        Iterator<AssignmentQuestion> iterator = assignment.getAssignmentQuestions().iterator();
        while(iterator.hasNext()){
            AssignmentQuestion existing = iterator.next();
            if(!requestIds.contains(existing.getQuestion().getId())){
                existing.setAssignment(null);
                iterator.remove();
            }
        }
        requestQuestions.forEach(requestQuestion -> {
            AssignmentQuestion existing = assignment.getAssignmentQuestions().stream()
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
                assignment.addAssignmentQuestion(assignmentQuestion);
            }
        });
    }

    public List<AssignmentResponse> getAssignmentByLessonId(Long id){
        return assignmentRepository.findByLessonId(id)
                .stream()
                .map(assignmentMapper::toAssignmentResponse)
                .toList();
    }
    public List<AssignmentResponse> getAssignmentByChapterId(Long id){
        return assignmentRepository.findByChapterId(id)
                .stream()
                .map(assignmentMapper::toAssignmentResponse)
                .toList();
    }
    public List<AssignmentResponse> getAssignmentByGradeId(Long id){
        return assignmentRepository.findByGradeId(id)
                .stream()
                .map(assignmentMapper::toAssignmentResponse)
                .toList();
    }
    public AssignmentResponse getAssigmentById(Long id){
        UUID userId = helperGetUser.getCurrentUserId();
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
        return assignmentMapper.toAssignmentResponse(assignment);
    }

    public Assignment getAssignmentOrThrow(Long id){
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
