package com.example.AIMath.modules.questionanswer.controller;


import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.service.QuestionService;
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
    ApiResponse<QuestionAnswerAdminResponse> createLessonContent(@RequestBody @Valid QuestionCreationRequest request) {
        return ApiResponse.<QuestionAnswerAdminResponse>builder()
                .result(questionService.createLessonContent(request))
                .build();
    }
    @PutMapping
    ApiResponse<QuestionAnswerAdminResponse> updateLessonContent(@RequestBody @Valid QuestionUpdateRequest request) {
        return ApiResponse.<QuestionAnswerAdminResponse>builder()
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
