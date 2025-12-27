package com.example.AIMath.modules.assignment.controller;

import com.example.AIMath.modules.assignment.dto.request.AssignmentFilterRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.service.AssignmentService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class AssignmentController {
    AssignmentService assignmentService;
    @GetMapping("/{id}")
    ApiResponse<AssignmentResponse> getAssignmentById(@PathVariable Long id) {
        return ApiResponse.<AssignmentResponse>builder()
                .result(assignmentService.getAssigmentById(id))
                .build();
    }
    @GetMapping("/lessons/{id}")
    ApiResponse<List<AssignmentResponse>> getAssignmentByLessonsId(@PathVariable Long id) {
        return ApiResponse.<List<AssignmentResponse>>builder()
                .result(assignmentService.getAssignmentByLessonId(id))
                .build();
    }
    @GetMapping("/chapters/{id}")
    ApiResponse<List<AssignmentResponse>> getAssignmentByChapterId(@PathVariable Long id) {
        return ApiResponse.<List<AssignmentResponse>>builder()
                .result(assignmentService.getAssignmentByChapterId(id))
                .build();
    }
    @GetMapping("/grades/{id}")
    ApiResponse<List<AssignmentResponse>> getAssignmentByGradeId(@PathVariable Long id) {
        return ApiResponse.<List<AssignmentResponse>>builder()
                .result(assignmentService.getAssignmentByGradeId(id))
                .build();
    }
}
