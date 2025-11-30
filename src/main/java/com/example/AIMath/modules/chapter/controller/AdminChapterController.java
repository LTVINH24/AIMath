package com.example.AIMath.modules.chapter.controller;

import com.example.AIMath.modules.chapter.dto.request.ChapterCreationRequest;
import com.example.AIMath.modules.chapter.dto.request.ChapterUpdateRequest;
import com.example.AIMath.modules.chapter.dto.response.ChapterResponse;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/chapters")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminChapterController {

    private final ChapterService chapterService;

    @PostMapping
    public ApiResponse<ChapterResponse> create(
            @RequestBody ChapterCreationRequest req
    ) {
        return ApiResponse.<ChapterResponse>builder()
                .result(chapterService.create(req))
                .build();
    }

    @PutMapping
    public ApiResponse<ChapterResponse> update(
            @RequestBody ChapterUpdateRequest req
    ) {
        return ApiResponse.<ChapterResponse>builder()
                .result(chapterService.update(req))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(
            @PathVariable Long id
    ) {
        chapterService.delete(id);
        return ApiResponse.<Void>builder()
                .build();
    }

    @PatchMapping("/{id}/reorder")
    public ApiResponse<ChapterResponse> reorder(
            @PathVariable Long id,
            @RequestParam Integer displayOrder
    ) {
        return ApiResponse.<ChapterResponse>builder()
                .result(chapterService.reorder(id, displayOrder))
                .build();
    }
    @GetMapping("/{id}")
    public ApiResponse<ChapterResponse> getAdminChapter(
            @PathVariable Long id
    ) {
        return ApiResponse.<ChapterResponse>builder()
                .result(chapterService.getById(id))
                .build();
    }
    @GetMapping("/grade/{gradeId}")
    public ApiResponse<List<ChapterResponse>> getChapters(
            @PathVariable Long gradeId
    ) {
        return ApiResponse.<List<ChapterResponse>>builder()
                .result(chapterService.getChaptersByGrade(gradeId))
                .build();
    }
}
