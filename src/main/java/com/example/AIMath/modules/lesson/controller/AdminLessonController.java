package com.example.AIMath.modules.lesson.controller;


import com.example.AIMath.modules.lesson.dto.request.LessonCreationRequest;
import com.example.AIMath.modules.lesson.dto.request.LessonUpdateRequest;
import com.example.AIMath.modules.lesson.dto.response.LessonResponse;
import com.example.AIMath.modules.lesson.service.LessonService;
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
public class AdminLessonController {
    LessonService lessonService;
    @PostMapping
    ApiResponse<LessonResponse> createLesson(@RequestBody @Valid LessonCreationRequest request) {
        return ApiResponse.<LessonResponse>builder()
                .result(lessonService.createLesson(request))
                .build();
    }
    @PutMapping
    ApiResponse<LessonResponse> updateLesson(@RequestBody @Valid LessonUpdateRequest request) {
        return ApiResponse.<LessonResponse>builder()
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
