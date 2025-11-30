package com.example.AIMath.modules.lessoncontent.controller;


import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentCreationRequest;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonUpdateRequest;
import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.service.LessonService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/lessons")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminLessonContentController {
    LessonService lessonService;
    @PostMapping
    ApiResponse<LessonContentResponse> createLesson(@RequestBody @Valid LessonContentCreationRequest request) {
        return ApiResponse.<LessonContentResponse>builder()
                .result(lessonService.createLesson(request))
                .build();
    }
    @PutMapping
    ApiResponse<LessonContentResponse> updateLesson(@RequestBody @Valid LessonUpdateRequest request) {
        return ApiResponse.<LessonContentResponse>builder()
                .result(lessonService.updateLesson(request))
                .build();
    }
    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteLesson(@PathVariable Long id) {
        lessonService.deleteLesson(id);
        return ApiResponse.<Void>builder()
                .message("Lesson deleted successfully")
                .build();
    }
}
