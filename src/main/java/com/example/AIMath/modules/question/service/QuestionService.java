package com.example.AIMath.modules.question.service;

import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.repository.LessonRepository;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.modules.question.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.question.dto.request.QuestionUpdateRequest;
import com.example.AIMath.modules.question.dto.response.QuestionAdminResponse;
import com.example.AIMath.modules.question.entity.Question;
import com.example.AIMath.modules.question.mapper.QuestionMapper;
import com.example.AIMath.modules.question.repository.QuestionRepository;
import com.example.AIMath.modules.questionanswer.entity.QuestionAnswer;
import com.example.AIMath.modules.questionanswer.mapper.QuestionAnswerMapper;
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
//    @Transactional
//    public QuestionAdminResponse updateLessonContent(QuestionUpdateRequest request){
//        Question question = getLessonContentOrThrow(request.getId());
//        questionMapper.updateLessonContent(question, request);
//        Lesson lesson = getLessonOrThrow(request.getLessonId());
//        question.setLesson(lesson);
//        question.setUpdatedAt(Instant.now());
//        return questionMapper.toLessonContentResponse(question);
//    }
//    @Transactional
//    public void deleteLesson(Long id){
//        Question question = getLessonContentOrThrow(id);
//        questionRepository.delete(question);
//    }
//
//    public QuestionAdminResponse getLessonContentById(Long id){
//        Question question = getLessonContentOrThrow(id);
//        return questionMapper.toLessonContentResponse(question);
//    }
//
//    private Lesson getLessonOrThrow(Long id){
//        return lessonRepository.findById(id)
//                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
//    }
//    private Question getLessonContentOrThrow(Long id){
//        return questionRepository.findById(id)
//                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
//    }
}
