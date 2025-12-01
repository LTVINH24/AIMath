package com.example.AIMath.modules.questionfillblank.controller;

import com.example.AIMath.modules.questionfillblank.dto.response.QuestionFillBlankAnswerAdminResponse;
import com.example.AIMath.modules.questionfillblank.service.QuestionFillBlankAnswerService;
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
public class QuestionFillBlankAnswerController {
    QuestionFillBlankAnswerService questionFillBlankAnswerService;

//    @GetMapping("/{id}")
//    ApiResponse<QuestionFillBlankAnswerAdminResponse> getLessonContentById(@PathVariable Long id) {
//        return ApiResponse.<QuestionFillBlankAnswerAdminResponse>builder()
//                .result(questionFillBlankAnswerService.getLessonContentById(id))
//                .build();
//    }
}
