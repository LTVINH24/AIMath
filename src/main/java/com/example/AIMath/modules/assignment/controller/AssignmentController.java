package com.example.AIMath.modules.assignment.controller;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lesson_contents")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class AssignmentController {
//    QuestionService questionService;
//
//    @GetMapping("/{id}")
//    ApiResponse<QuestionAdminResponse> getLessonContentById(@PathVariable Long id) {
//        return ApiResponse.<QuestionAdminResponse>builder()
//                .result(questionService.getLessonContentById(id))
//                .build();
//    }
}
