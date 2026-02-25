package com.example.AIMath.modules.question.service;

import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.repository.LessonRepository;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.question.dto.request.QuestionFilterRequest;
import com.example.AIMath.modules.question.dto.request.QuestionUpdateRequest;
import com.example.AIMath.modules.question.dto.response.QuestionAdminResponse;
import com.example.AIMath.modules.question.dto.response.QuestionResponse;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.mapper.QuestionMapper;
import com.example.AIMath.modules.question.repository.QuestionRepository;
import com.example.AIMath.modules.question.repository.QuestionSpecs;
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
public class QuestionService {
    QuestionRepository questionRepository;
    QuestionMapper questionMapper;
    QuestionAnswerMapper questionAnswerMapper;
    QuestionFillBlankAnswerMapper questionFillBlankAnswerMapper;
    LessonRepository lessonRepository;
    LessonService lessonService;
    @Transactional
    public QuestionAdminResponse createQuestion(QuestionCreationRequest request){
        Question question = questionMapper.toQuestionEntity(request);
        Lesson lesson = lessonService.getLessonOrThrow (request.getLessonId());
        question.setLesson(lesson);
        if(request.getQuestionAnswers() != null){
           request.getQuestionAnswers().forEach(answerRequest -> {
               QuestionAnswer questionAnswer = questionAnswerMapper.toQuestionAnswerEntity(answerRequest);
               question.addQuestionAnswer(questionAnswer);
           });
        }
        if(request.getQuestionFillBlankAnswers() != null){
            request.getQuestionFillBlankAnswers().forEach(fillAnswerRequest -> {
                QuestionFillBlankAnswer questionAnswer = questionFillBlankAnswerMapper.toQuestionFillBlankAnswerEntity(fillAnswerRequest);
                question.addQuestionFillBlankAnswer(questionAnswer);
            });
        }
        return questionMapper.toQuestionAdminResponse(questionRepository.save(question));
    }
//
    @Transactional
    public QuestionAdminResponse updateQuestion(QuestionUpdateRequest request){
        Question question = getQuestionOrThrow(request.getId());
        questionMapper.updateQuestion(question, request);
        Lesson lesson = lessonService.getLessonOrThrow(request.getLessonId());
        question.setLesson(lesson);
        question.setUpdatedAt(Instant.now());
        if(request.getQuestionAnswers() != null){
            updateQuestionAnswers(question, request.getQuestionAnswers());
        }
        if(request.getQuestionFillBlankAnswers() != null){
            updateQuestionFillBlankAnswers(question, request.getQuestionFillBlankAnswers());
        }
        return questionMapper.toQuestionAdminResponse(questionRepository.save(question));
    }

    @Transactional
    public void deleteQuestion(Long id){
        Question question = getQuestionOrThrow(id);
        questionRepository.delete(question);
    }
    private void updateQuestionAnswers(Question question, List<AnswerUpdateRequest> request)
    {
        Set<Long> requestAnswerIds = request.stream()
                .map(AnswerUpdateRequest::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        // Remove answers not in the request
        Iterator<QuestionAnswer> iterator = question.getQuestionAnswers().iterator();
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
               question.addQuestionAnswer(questionAnswer);
            }
            else{
               question.getQuestionAnswers().stream()
                       .filter(answer ->answer.getId().equals(answerRequest.getId()))
                       .findFirst()
                       .ifPresent(answer -> {
                            questionAnswerMapper.updateQuestionAnswer(answer, answerRequest);
                       });
            }
        });
    }

    private void updateQuestionFillBlankAnswers(Question question, List<FillBlankAnswerUpdateRequest> request)
    {
        Set<Long> requestAnswerIds = request.stream()
                .map(FillBlankAnswerUpdateRequest::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        // Remove answers not in the request
        Iterator<QuestionFillBlankAnswer> iterator = question.getQuestionFillBlankAnswers().iterator();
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
                question.addQuestionFillBlankAnswer(questionFillBlankAnswer);
            }
            else{
                question.getQuestionFillBlankAnswers().stream()
                        .filter(answer ->answer.getId().equals(answerRequest.getId()))
                        .findFirst()
                        .ifPresent(answer -> {
                            questionFillBlankAnswerMapper.updateQuestionFillBlankAnswer(answer, answerRequest);
                        });
            }
        });
    }

    public QuestionResponse getQuestionById(Long id){
        Question question = getQuestionOrThrow(id);
        return questionMapper.toQuestionResponse(question);
    }

    public QuestionAdminResponse getAdminQuestionById(Long id) {
        Question question = getQuestionOrThrow(id);
        return questionMapper.toQuestionAdminResponse(question);
    }


    public Question getQuestionOrThrow(Long id){
        return questionRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }

    public Page<QuestionAdminResponse> getAllQuestions(Pageable pageable, QuestionFilterRequest filterRequest){
        Specification<Question> spec = QuestionSpecs.filterBy(filterRequest);
        return questionRepository.findAll(spec, pageable)
                .map(questionMapper::toQuestionAdminResponse);
    }
}
