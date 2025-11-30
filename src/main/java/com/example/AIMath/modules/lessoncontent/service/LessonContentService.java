package com.example.AIMath.modules.lessoncontent.service;

import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.repository.LessonRepository;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentCreationRequest;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentUpdateRequest;
import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.entity.LessonContent;
import com.example.AIMath.modules.lessoncontent.mapper.LessonContentMapper;
import com.example.AIMath.modules.lessoncontent.repository.LessonContentRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LessonContentService {
    LessonContentRepository lessonContentRepository;
    LessonContentMapper lessonContentMapper;
    LessonRepository lessonRepository;
    public LessonContentResponse createLessonContent(LessonContentCreationRequest request){
        LessonContent lessonContent = lessonContentMapper.toLessonContentEntity(request);
        Lesson lesson = getLessonOrThrow(request.getLessonId());
        lessonContent.setLesson(lesson);
        return lessonContentMapper.toLessonResponse(lessonContentRepository.save(lessonContent));
    }

    @Transactional
    public LessonContentResponse updateLessonContent(LessonContentUpdateRequest request){
        LessonContent lessonContent = getLessonContentOrThrow(request.getId());
        lessonContentMapper.updateLesson(lessonContent, request);
        Lesson lesson = getLessonOrThrow(request.getLessonId());
        lessonContent.setLesson(lesson);
        return lessonContentMapper.toLessonResponse(lessonContent);
    }
    @Transactional
    public void deleteLesson(Long id){
        LessonContent lessonContent = getLessonContentOrThrow(id);
        lessonContentRepository.delete(lessonContent);
    }

    public List<LessonContentResponse> getLessonsByChapterId(Long chapterId){
        return lessonContentRepository.findByChapterIdOrderByDisplayOrderAsc(chapterId)
                .stream()
                .map(lessonContentMapper::toLessonResponse)
                .toList();
    }
    public LessonContentResponse getLessonById(Long id){
        LessonContent lessonContent = getLessonOrThrow(id);
        return lessonContentMapper.toLessonResponse(lessonContent);
    }

    private Lesson getLessonOrThrow(Long id){
        return lessonRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    private LessonContent getLessonContentOrThrow(Long id){
        return lessonContentRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
