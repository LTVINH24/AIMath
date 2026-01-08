package com.example.AIMath.modules.lessoncontent.controller;

import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.service.LessonContentService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lesson-contents")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class LessonContentController {
    LessonContentService lessonContentService;

    @GetMapping("/{id}")
    ApiResponse<LessonContentResponse> getLessonContentById(@PathVariable Long id) {
        return ApiResponse.<LessonContentResponse>builder()
                .result(lessonContentService.getLessonContentById(id))
                .build();
    }
}
