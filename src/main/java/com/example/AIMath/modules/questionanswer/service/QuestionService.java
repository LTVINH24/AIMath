package com.example.AIMath.modules.questionanswer.service;

import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.repository.LessonRepository;
import com.example.AIMath.modules.questionanswer.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.questionanswer.dto.request.QuestionUpdateRequest;
import com.example.AIMath.modules.questionanswer.dto.response.QuestionResponse;
import com.example.AIMath.modules.questionanswer.entity.Question;
import com.example.AIMath.modules.questionanswer.mapper.QuestionMapper;
import com.example.AIMath.modules.questionanswer.repository.QuestionRepository;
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
    LessonRepository lessonRepository;
    public QuestionResponse createLessonContent(QuestionCreationRequest request){
        Question question = questionMapper.toLessonContentEntity(request);
        System.out.println(question);
        Lesson lesson = getLessonOrThrow(request.getLessonId());
        question.setLesson(lesson);
        return questionMapper.toLessonContentResponse(questionRepository.save(question));
    }

    @Transactional
    public QuestionResponse updateLessonContent(QuestionUpdateRequest request){
        Question question = getLessonContentOrThrow(request.getId());
        questionMapper.updateLessonContent(question, request);
        Lesson lesson = getLessonOrThrow(request.getLessonId());
        question.setLesson(lesson);
        question.setUpdatedAt(Instant.now());
        return questionMapper.toLessonContentResponse(question);
    }
    @Transactional
    public void deleteLesson(Long id){
        Question question = getLessonContentOrThrow(id);
        questionRepository.delete(question);
    }

    public QuestionResponse getLessonContentById(Long id){
        Question question = getLessonContentOrThrow(id);
        return questionMapper.toLessonContentResponse(question);
    }

    private Lesson getLessonOrThrow(Long id){
        return lessonRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    private Question getLessonContentOrThrow(Long id){
        return questionRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
