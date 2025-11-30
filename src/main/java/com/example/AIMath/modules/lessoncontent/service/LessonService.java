package com.example.AIMath.modules.lessoncontent.service;

import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.chapter.repository.ChapterRepository;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentCreationRequest;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonUpdateRequest;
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
public class LessonService {
    LessonContentRepository lessonContentRepository;
    LessonContentMapper lessonContentMapper;
    ChapterRepository chapterRepository;
    public LessonContentResponse createLesson(LessonContentCreationRequest request){
        LessonContent lessonContent = lessonContentMapper.toLessonEntity(request);
        Chapter chapter = getChapterOrThrow(request.getChapterId());
        lessonContent.setChapter(chapter);
        return lessonContentMapper.toLessonResponse(lessonContentRepository.save(lessonContent));
    }
    @Transactional
    public LessonContentResponse updateLesson(LessonUpdateRequest request){
        LessonContent lessonContent = getLessonOrThrow(request.getId());
        lessonContentMapper.updateLesson(lessonContent, request);
        Chapter chapter = getChapterOrThrow(request.getChapterId());
        lessonContent.setChapter(chapter);
        return lessonContentMapper.toLessonResponse(lessonContent);
    }
    @Transactional
    public void deleteLesson(Long id){
        LessonContent lessonContent = getLessonOrThrow(id);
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
    private Chapter getChapterOrThrow(Long id){
        return chapterRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    private LessonContent getLessonOrThrow(Long id){
        return lessonContentRepository.findById(id)
                .orElseThrow(()->new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
