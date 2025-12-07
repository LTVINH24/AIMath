package com.example.AIMath.modules.questionanswer.controller;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lesson_contents")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class QuestionAnswerController {
//    QuestionService questionService;
//
//    @GetMapping("/{id}")
//    ApiResponse<QuestionAnswerAdminResponse> getLessonContentById(@PathVariable Long id) {
//        return ApiResponse.<QuestionAnswerAdminResponse>builder()
//                .result(questionService.getLessonContentById(id))
//                .build();
//    }
}
