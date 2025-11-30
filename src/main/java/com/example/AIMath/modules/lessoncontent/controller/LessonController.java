package com.example.AIMath.modules.lessoncontent.controller;

import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.service.LessonService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class LessonController {
    LessonService lessonService;
    @GetMapping("/chapters/{chapterId}/lessons")
    ApiResponse<List<LessonContentResponse>> getLessonsByChapterId(@PathVariable Long chapterId) {
        return ApiResponse.<List<LessonContentResponse>>builder()
                .result(lessonService.getLessonsByChapterId(chapterId))
                .build();
    }
    @GetMapping("/lessons/{id}")
    ApiResponse<LessonContentResponse> getLessonById(@PathVariable Long id) {
        return ApiResponse.<LessonContentResponse>builder()
                .result(lessonService.getLessonById(id))
                .build();
    }
}
