package com.example.AIMath.modules.chapter.controller;

import com.example.AIMath.modules.chapter.dto.response.ChapterResponse;
import com.example.AIMath.modules.chapter.service.ChapterService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChapterController {

    private final ChapterService chapterService;

    @GetMapping("/grades/{gradeId}/chapters")
    public ApiResponse<List<ChapterResponse>> getChapters(
            @PathVariable Long gradeId
    ) {
        return ApiResponse.<List<ChapterResponse>>builder()
                .result(chapterService.getChaptersByGrade(gradeId))
                .build();
    }

    @GetMapping("/chapters/{id}")
    public ApiResponse<ChapterResponse> getChapter(
            @PathVariable Long id
    ) {
        return ApiResponse.<ChapterResponse>builder()
                .result(chapterService.getById(id))
                .build();
    }
}
