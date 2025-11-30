package com.example.AIMath.modules.lessoncontent.controller;


import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentCreationRequest;
import com.example.AIMath.modules.lessoncontent.dto.request.LessonContentUpdateRequest;
import com.example.AIMath.modules.lessoncontent.dto.response.LessonContentResponse;
import com.example.AIMath.modules.lessoncontent.service.LessonContentService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/lesson_contents")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminLessonContentController {
    LessonContentService lessonContentService;
    @PostMapping
    ApiResponse<LessonContentResponse> createLessonContent(@RequestBody @Valid LessonContentCreationRequest request) {
        return ApiResponse.<LessonContentResponse>builder()
                .result(lessonContentService.createLessonContent(request))
                .build();
    }
    @PutMapping
    ApiResponse<LessonContentResponse> updateLessonContent(@RequestBody @Valid LessonContentUpdateRequest request) {
        return ApiResponse.<LessonContentResponse>builder()
                .result(lessonContentService.updateLessonContent(request))
                .build();
    }
    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteLesson(@PathVariable Long id) {
        lessonContentService.deleteLesson(id);
        return ApiResponse.<Void>builder()
                .message("Lesson content deleted successfully")
                .build();
    }
}
