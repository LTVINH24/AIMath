package com.example.AIMath.modules.assignment.controller;

import com.example.AIMath.modules.assignment.dto.request.AssignmentFilterRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUserFilterRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.service.AssignmentService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springdoc.core.annotations.ParameterObject;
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
    @GetMapping()
    ApiResponse<List<AssignmentResponse>> getAllAssignment(@ParameterObject AssignmentUserFilterRequest filter) {
        return ApiResponse.<List<AssignmentResponse>>builder()
                .result(assignmentService.getAllAssignmentsForUser(filter))
                .build();
    }
    @GetMapping("/lessons/{id}")
    ApiResponse<List<AssignmentResponse>> getAssignmentByLessonsId(@PathVariable Long id) {
        return ApiResponse.<List<AssignmentResponse>>builder()
                .result(assignmentService.getAssignmentByLessonId(id))
                .build();
    }
}
