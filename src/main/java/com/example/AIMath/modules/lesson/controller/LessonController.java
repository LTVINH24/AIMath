package com.example.AIMath.modules.lesson.controller;

import com.example.AIMath.modules.lesson.dto.response.LessonDetailResponse;
import com.example.AIMath.modules.lesson.dto.response.LessonResponse;
import com.example.AIMath.modules.lesson.service.LessonService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class LessonController {
    LessonService lessonService;
    @GetMapping("/chapters/{chapterId}/lessons")
    ApiResponse<List<LessonResponse>> getLessonsByChapterId(@PathVariable Long chapterId) {
        return ApiResponse.<List<LessonResponse>>builder()
                .result(lessonService.getLessonsByChapterId(chapterId))
                .build();
    }
    @GetMapping("/lessons/{id}")
    ApiResponse<LessonDetailResponse> getLessonById(@PathVariable Long id) {
        return ApiResponse.<LessonDetailResponse>builder()
                .result(lessonService.getLessonById(id))
                .build();
    }
}
