package com.example.AIMath.modules.questionfillblank.controller;


import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.service.QuestionService;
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
public class AdminQuestionController {
    QuestionService questionService;
    @PostMapping
    ApiResponse<QuestionFillBlankAnswerAdminResponse> createLessonContent(@RequestBody @Valid QuestionCreationRequest request) {
        return ApiResponse.<QuestionFillBlankAnswerAdminResponse>builder()
                .result(questionService.createLessonContent(request))
                .build();
    }
    @PutMapping
    ApiResponse<QuestionFillBlankAnswerAdminResponse> updateLessonContent(@RequestBody @Valid QuestionUpdateRequest request) {
        return ApiResponse.<QuestionFillBlankAnswerAdminResponse>builder()
                .result(questionService.updateLessonContent(request))
                .build();
    }
    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteLesson(@PathVariable Long id) {
        questionService.deleteLesson(id);
        return ApiResponse.<Void>builder()
                .build();
    }
}
