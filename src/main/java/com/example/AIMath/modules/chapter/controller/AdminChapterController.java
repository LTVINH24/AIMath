package com.example.AIMath.modules.chapter.controller;

import com.example.AIMath.modules.chapter.dto.request.ChapterCreationRequest;
import com.example.AIMath.modules.chapter.dto.request.ChapterUpdateRequest;
import com.example.AIMath.modules.chapter.dto.response.ChapterResponse;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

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

    @PutMapping("/{id}")
    public ApiResponse<ChapterResponse> update(
            @PathVariable Long id,
            @RequestBody ChapterUpdateRequest req
    ) {
        return ApiResponse.<ChapterResponse>builder()
                .result(chapterService.update(id, req))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(
            @PathVariable Long id
    ) {
        chapterService.delete(id);
        return ApiResponse.<Void>builder()
                .message("Chapter deleted successfully")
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
}
