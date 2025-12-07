package com.example.AIMath.modules.questionanswer.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class QuestionAnswerService {
//    QuestionRepository questionRepository;
//    QuestionAnswerMapper questionMapper;
//    LessonRepository lessonRepository;
//    public QuestionAnswerAdminResponse createLessonContent(QuestionCreationRequest request){
//        Question question = questionMapper.toLessonContentEntity(request);
//        System.out.println(question);
//        Lesson lesson = getLessonOrThrow(request.getLessonId());
//        question.setLesson(lesson);
//        return questionMapper.toLessonContentResponse(questionRepository.save(question));
//    }
//
//    @Transactional
//    public QuestionAnswerAdminResponse updateLessonContent(QuestionUpdateRequest request){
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
//    public QuestionAnswerAdminResponse getLessonContentById(Long id){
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
