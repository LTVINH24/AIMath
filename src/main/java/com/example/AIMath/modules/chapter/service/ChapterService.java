package com.example.AIMath.modules.chapter.service;

import com.example.AIMath.modules.chapter.dto.request.ChapterCreationRequest;
import com.example.AIMath.modules.chapter.dto.request.ChapterUpdateRequest;
import com.example.AIMath.modules.chapter.dto.response.ChapterResponse;
import com.example.AIMath.modules.chapter.entity.Chapter;
import com.example.AIMath.modules.chapter.mapper.ChapterMapper;
import com.example.AIMath.modules.chapter.repository.ChapterRepository;
import com.example.AIMath.modules.grade.entity.Grade;
import com.example.AIMath.modules.grade.repository.GradeRepository;
import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ChapterService {

    private final ChapterRepository chapterRepo;
    private final GradeRepository gradeRepo;
    private final ChapterMapper mapper;
    private final HelperGetUser helperGetUser;
    public List<ChapterResponse> getChaptersByGrade(Long gradeId) {
        return chapterRepo.findByGradeIdOrderByDisplayOrderAsc(gradeId)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ChapterResponse getById(Long id) {
        Chapter chapter = getChapterOrThrow(id);
        return mapper.toResponse(chapter);
    }
    public List<ChapterResponse> getUserChaptersById( ){
        User user = helperGetUser.getCurrentUser();
        return chapterRepo.findByGradeIdOrderByDisplayOrderAsc(user.getGrade())
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ChapterResponse create(ChapterCreationRequest req) {

        Grade grade = getGradeOrThrow(req.getGradeId());

        Chapter chapter = mapper.toEntity(req);
        chapter.setGrade(grade);
        chapter.setCreatedAt(Instant.now());
        chapter.setUpdatedAt(Instant.now());

        chapterRepo.save(chapter);
        return mapper.toResponse(chapter);
    }

    public ChapterResponse update( ChapterUpdateRequest req) {
        Chapter chapter = getChapterOrThrow(req.getId());

        // Update normal fields
        mapper.updateChapter(chapter, req);

        // Update grade if provided
        if (req.getGradeId() != null) {
            Grade grade = getGradeOrThrow(req.getGradeId());
            chapter.setGrade(grade);
        }

        chapter.setUpdatedAt(Instant.now());

        chapterRepo.save(chapter);
        return mapper.toResponse(chapter);
    }

    public void delete(Long id) {
        Chapter chapter = getChapterOrThrow(id);
        chapterRepo.delete(chapter);
    }

    public ChapterResponse reorder(Long id, Integer newOrder) {
        Chapter chapter = getChapterOrThrow(id);

        chapter.setDisplayOrder(newOrder);
        chapterRepo.save(chapter);

        return mapper.toResponse(chapter);
    }

    // Helpers functions
    public Grade getGradeOrThrow(Long gradeId) {
        return gradeRepo.findById(gradeId)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }

    public Chapter getChapterOrThrow(Long chapterId) {
        return chapterRepo.findById(chapterId)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }

    public List<Chapter> getChaptersByGradeAndSemester(Long gradeId, String semester) {
        return chapterRepo.findByGradeIdAndSemester(gradeId, semester);
    }

    public List<Chapter> getChaptersByIds(List<Long> chapterIds) {
        return chapterRepo.findAllById(chapterIds);
    }

}
