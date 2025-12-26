package com.example.AIMath.modules.lesson.service;

import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.chapter.repository.ChapterRepository;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.modules.lesson.dto.request.LessonCreationRequest;
import com.example.AIMath.modules.lesson.dto.request.LessonUpdateRequest;
import com.example.AIMath.modules.lesson.dto.response.LessonDetailResponse;
import com.example.AIMath.modules.lesson.dto.response.LessonResponse;
import com.example.AIMath.modules.lesson.entity.Lesson;
import com.example.AIMath.modules.lesson.mapper.LessonMapper;
import com.example.AIMath.modules.lesson.repository.LessonRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LessonService {
    LessonRepository lessonRepository;
    LessonMapper lessonMapper;
    ChapterRepository chapterRepository;
    public LessonResponse createLesson(LessonCreationRequest request){
        Lesson lesson = lessonMapper.toLessonEntity(request);
        Chapter chapter = getChapterOrThrow(request.getChapterId());
        lesson.setChapter(chapter);
        return lessonMapper.toLessonResponse(lessonRepository.save(lesson));
    }
    @Transactional
    public LessonResponse updateLesson(LessonUpdateRequest request){
        Lesson lesson = getLessonOrThrow(request.getId());
        lessonMapper.updateLesson(lesson, request);
        Chapter chapter = getChapterOrThrow(request.getChapterId());
        lesson.setChapter(chapter);
        lesson.setUpdatedAt(Instant.now());
        return lessonMapper.toLessonResponse(lesson);
    }
    @Transactional
    public void deleteLesson(Long id){
        Lesson lesson = getLessonOrThrow(id);
        lessonRepository.delete(lesson);
    }
    public List<LessonResponse> getLessonsByChapterId(Long chapterId){
        return lessonRepository.findByChapterIdOrderByDisplayOrderAsc(chapterId)
                .stream()
                .map(lessonMapper::toLessonResponse)
                .toList();
    }
    public LessonDetailResponse getLessonById(Long id){
        Lesson lesson = getLessonOrThrow(id);
        return lessonMapper.toLessonDetailResponse(lesson);
    }
    private Chapter getChapterOrThrow(Long id){
        return chapterRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    public Lesson getLessonOrThrow(Long id){
        return lessonRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    public List<Lesson> getLessonsByIds(List<Long> ids){
        return lessonRepository.findAllById(ids);
    }
    public List<Lesson> getAllLessonsByChapterId(Long chapterId){
        return lessonRepository.findByChapterIdOrderByDisplayOrderAsc(chapterId);
    }
}
