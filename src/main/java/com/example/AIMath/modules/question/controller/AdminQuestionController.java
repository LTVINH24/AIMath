package com.example.AIMath.modules.question.controller;


import com.example.AIMath.modules.question.dto.request.QuestionCreationRequest;
import com.example.AIMath.modules.question.dto.request.QuestionFilterRequest;
import com.example.AIMath.modules.question.dto.request.QuestionUpdateRequest;
import com.example.AIMath.modules.question.dto.response.QuestionAdminResponse;
import com.example.AIMath.modules.question.service.QuestionService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/questions")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminQuestionController {
    QuestionService questionService;
    @PostMapping
    ApiResponse<QuestionAdminResponse> createQuestion(@RequestBody @Valid QuestionCreationRequest request) {
        return ApiResponse.<QuestionAdminResponse>builder()
                .result(questionService.createQuestion(request))
                .build();
    }
    @PutMapping
    ApiResponse<QuestionAdminResponse> updateQuestion(@RequestBody @Valid QuestionUpdateRequest request) {
        return ApiResponse.<QuestionAdminResponse>builder()
                .result(questionService.updateQuestion(request))
                .build();
    }
    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return ApiResponse.<Void>builder()

                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<QuestionAdminResponse> getQuestionById(@PathVariable Long id) {
        return ApiResponse.<QuestionAdminResponse>builder()
                .result(questionService.getAdminQuestionById(id))
                .build();
    }

    @GetMapping()
   ApiResponse<Page<QuestionAdminResponse>> getAllQuestions(
            @ModelAttribute QuestionFilterRequest request,
            @PageableDefault(size = 10) Pageable pageable)
    {
        return ApiResponse.<Page<QuestionAdminResponse>> builder()
                .result(questionService.getAllQuestions(pageable,request))
                .build();
    }
}
