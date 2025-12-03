package com.example.AIMath.modules.assignment.controller;


import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentAdminResponse;
import com.example.AIMath.modules.assignment.service.AssignmentService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/questions")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminAssignmentController {
    AssignmentService assignmentService;
    @PostMapping
    ApiResponse<AssignmentAdminResponse> createQuestion(@RequestBody @Valid AssignmentCreationRequest request) {
        return ApiResponse.<AssignmentAdminResponse>builder()
                .result(assignmentService.createQuestion(request))
                .build();
    }
    @PutMapping
    ApiResponse<AssignmentAdminResponse> updateLessonContent(@RequestBody @Valid AssignmentUpdateRequest request) {
        return ApiResponse.<AssignmentAdminResponse>builder()
                .result(assignmentService.updateQuestion(request))
                .build();
    }
    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteQuestion(@PathVariable Long id) {
        assignmentService.deleteQuestion(id);
        return ApiResponse.<Void>builder()
                .build();
    }
}
