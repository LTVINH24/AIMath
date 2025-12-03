package com.example.AIMath.modules.assignment.service;

import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentAdminResponse;
import com.example.AIMath.modules.assignment.entity.Assignment;
import com.example.AIMath.modules.assignment.mapper.AssignmentMapper;
import com.example.AIMath.modules.assignment.repository.AssignmentRepository;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.repository.LessonRepository;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.questionanswer.dto.request.AnswerUpdateRequest;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionanswer.mapper.QuestionAnswerMapper;
import com.example.AIMath.modules.questionfillblank.dto.request.FillBlankAnswerUpdateRequest;
import com.example.AIMath.modules.questionfillblank.entity.QuestionFillBlankAnswer;
import com.example.AIMath.modules.questionfillblank.mapper.QuestionFillBlankAnswerMapper;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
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
public class AssignmentService {
    AssignmentRepository assignmentRepository;
    AssignmentMapper assignmentMapper;
    QuestionAnswerMapper questionAnswerMapper;
    QuestionFillBlankAnswerMapper questionFillBlankAnswerMapper;
    LessonRepository lessonRepository;
    LessonService lessonService;
    @Transactional
    public AssignmentAdminResponse createQuestion(AssignmentCreationRequest request){
        Assignment assignment = assignmentMapper.toQuestionEntity(request);
        Lesson lesson = lessonService.getLessonOrThrow (request.getLessonId());
        assignment.setLesson(lesson);
        if(request.getQuestionAnswers() != null){
           request.getQuestionAnswers().forEach(answerRequest -> {
               QuestionAnswer questionAnswer = questionAnswerMapper.toQuestionAnswerEntity(answerRequest);
               assignment.addQuestionAnswer(questionAnswer);
           });
        }
        if(request.getQuestionFillBlankAnswers() != null){
            request.getQuestionFillBlankAnswers().forEach(fillAnswerRequest -> {
                QuestionFillBlankAnswer questionAnswer = questionFillBlankAnswerMapper.toQuestionFillBlankAnswerEntity(fillAnswerRequest);
                assignment.addQuestionFillBlankAnswer(questionAnswer);
            });
        }
        return assignmentMapper.toQuestionAdminResponse(assignmentRepository.save(assignment));
    }
//
    @Transactional
    public AssignmentAdminResponse updateQuestion(AssignmentUpdateRequest request){
        Assignment assignment = getQuestionOrThrow(request.getId());
        assignmentMapper.updateQuestion(assignment, request);
        Lesson lesson = lessonService.getLessonOrThrow(request.getLessonId());
        assignment.setLesson(lesson);
        assignment.setUpdatedAt(Instant.now());
        if(request.getQuestionAnswers() != null){
            updateQuestionAnswers(assignment, request.getQuestionAnswers());
        }
        if(request.getQuestionFillBlankAnswers() != null){
            updateQuestionFillBlankAnswers(assignment, request.getQuestionFillBlankAnswers());
        }
        return assignmentMapper.toQuestionAdminResponse(assignmentRepository.save(assignment));
    }

    @Transactional
    public void deleteQuestion(Long id){
        Assignment assignment = getQuestionOrThrow(id);
        assignmentRepository.delete(assignment);
    }
    private void updateQuestionAnswers(Assignment assignment, List<AnswerUpdateRequest> request)
    {
        Set<Long> requestAnswerIds = request.stream()
                .map(AnswerUpdateRequest::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        // Remove answers not in the request
        Iterator<QuestionAnswer> iterator = assignment.getQuestionAnswers().iterator();
        while (iterator.hasNext()) {
            QuestionAnswer answer = iterator.next();
            if (!requestAnswerIds.contains(answer.getId())) {
                answer.setQuestion(null);
                iterator.remove();
            }
        }
        // Update existing answers and add new ones
        request.forEach(answerRequest -> {
            if(answerRequest.getId() == null)
            {
               QuestionAnswer questionAnswer = questionAnswerMapper.toQuestionAnswerEntity(answerRequest);
               assignment.addQuestionAnswer(questionAnswer);
            }
            else{
               assignment.getQuestionAnswers().stream()
                       .filter(answer ->answer.getId().equals(answerRequest.getId()))
                       .findFirst()
                       .ifPresent(answer -> {
                            questionAnswerMapper.updateQuestionAnswer(answer, answerRequest);
                       });
            }
        });
    }

    private void updateQuestionFillBlankAnswers(Assignment assignment, List<FillBlankAnswerUpdateRequest> request)
    {
        Set<Long> requestAnswerIds = request.stream()
                .map(FillBlankAnswerUpdateRequest::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        // Remove answers not in the request
        Iterator<QuestionFillBlankAnswer> iterator = assignment.getQuestionFillBlankAnswers().iterator();
        while (iterator.hasNext()) {
            QuestionFillBlankAnswer answer = iterator.next();
            if (!requestAnswerIds.contains(answer.getId())) {
                answer.setQuestion(null);
                iterator.remove();
            }
        }
        // Update existing answers and add new ones
        request.forEach(answerRequest -> {
            if(answerRequest.getId() == null)
            {
                QuestionFillBlankAnswer questionFillBlankAnswer = questionFillBlankAnswerMapper.toQuestionFillBlankAnswerEntity(answerRequest);
                assignment.addQuestionFillBlankAnswer(questionFillBlankAnswer);
            }
            else{
                assignment.getQuestionFillBlankAnswers().stream()
                        .filter(answer ->answer.getId().equals(answerRequest.getId()))
                        .findFirst()
                        .ifPresent(answer -> {
                            questionFillBlankAnswerMapper.updateQuestionFillBlankAnswer(answer, answerRequest);
                        });
            }
        });
    }



    private Assignment getQuestionOrThrow(Long id){
        return assignmentRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
