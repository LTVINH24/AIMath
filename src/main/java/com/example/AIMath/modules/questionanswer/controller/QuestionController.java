package com.example.AIMath.modules.questionanswer.controller;

import com.example.AIMath.modules.questionanswer.dto.response.QuestionAnswerAdminResponse;
import com.example.AIMath.modules.questionanswer.service.QuestionService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lesson_contents")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class QuestionController {
    QuestionService questionService;

    @GetMapping("/{id}")
    ApiResponse<QuestionAnswerAdminResponse> getLessonContentById(@PathVariable Long id) {
        return ApiResponse.<QuestionAnswerAdminResponse>builder()
                .result(questionService.getLessonContentById(id))
                .build();
    }
}
