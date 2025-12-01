package com.example.AIMath.modules.question.controller;

import com.example.AIMath.modules.question.dto.response.QuestionAdminResponse;
import com.example.AIMath.modules.question.service.QuestionService;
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
//    QuestionService questionService;
//
//    @GetMapping("/{id}")
//    ApiResponse<QuestionAdminResponse> getLessonContentById(@PathVariable Long id) {
//        return ApiResponse.<QuestionAdminResponse>builder()
//                .result(questionService.getLessonContentById(id))
//                .build();
//    }
}
