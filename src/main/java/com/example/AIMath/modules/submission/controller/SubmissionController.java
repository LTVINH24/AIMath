package com.example.AIMath.modules.submission.controller;

import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.service.SubmissionService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class SubmissionController {
    SubmissionService submissionService;
    @GetMapping("/lessons/{id}")
    ApiResponse<List<SubmissionResponse>> getAssignmentByLessonsId(@PathVariable Long id) {
        return ApiResponse.<List<SubmissionResponse>>builder()
                .result(submissionService.getAssignmentByLessonId(id))
                .build();
    }
    @GetMapping("/chapters/{id}")
    ApiResponse<List<SubmissionResponse>> getAssignmentByChapterId(@PathVariable Long id) {
        return ApiResponse.<List<SubmissionResponse>>builder()
                .result(submissionService.getAssignmentByChapterId(id))
                .build();
    }
    @GetMapping("/grades/{id}")
    ApiResponse<List<SubmissionResponse>> getAssignmentByGradeId(@PathVariable Long id) {
        return ApiResponse.<List<SubmissionResponse>>builder()
                .result(submissionService.getAssignmentByGradeId(id))
                .build();
    }
}
