package com.example.AIMath.modules.questionfillblank.service;

import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.repository.LessonRepository;
import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.mapper.QuestionFillBlankAnswerMapper;
import com.example.AIMath.modules.questionfillblank.repository.QuestionRepository;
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
//    QuestionRepository questionRepository;
//    QuestionFillBlankAnswerMapper questionFillBlankAnswerMapper;
//    LessonRepository lessonRepository;
//    public QuestionFillBlankAnswerAdminResponse createLessonContent(QuestionCreationRequest request){
//        Question question = questionFillBlankAnswerMapper.toLessonContentEntity(request);
//        System.out.println(question);
//        Lesson lesson = getLessonOrThrow(request.getLessonId());
//        question.setLesson(lesson);
//        return questionFillBlankAnswerMapper.toLessonContentResponse(questionRepository.save(question));
//    }
//
//    @Transactional
//    public QuestionFillBlankAnswerAdminResponse updateLessonContent(QuestionUpdateRequest request){
//        Question question = getLessonContentOrThrow(request.getId());
//        questionFillBlankAnswerMapper.updateLessonContent(question, request);
//        Lesson lesson = getLessonOrThrow(request.getLessonId());
//        question.setLesson(lesson);
//        question.setUpdatedAt(Instant.now());
//        return questionFillBlankAnswerMapper.toLessonContentResponse(question);
//    }
//    @Transactional
//    public void deleteLesson(Long id){
//        Question question = getLessonContentOrThrow(id);
//        questionRepository.delete(question);
//    }
//
//    public QuestionFillBlankAnswerAdminResponse getLessonContentById(Long id){
//        Question question = getLessonContentOrThrow(id);
//        return questionFillBlankAnswerMapper.toLessonContentResponse(question);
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
