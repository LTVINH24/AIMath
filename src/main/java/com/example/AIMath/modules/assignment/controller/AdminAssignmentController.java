package com.example.AIMath.modules.assignment.controller;


import com.example.AIMath.modules.assignment.dto.request.AssignmentCreationRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentFilterRequest;
import com.example.AIMath.modules.assignment.dto.request.AssignmentUpdateRequest;
import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.assignment.service.AssignmentService;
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
@RequestMapping("/api/admin/assignments")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminAssignmentController {
    AssignmentService assignmentService;
    @PostMapping
    ApiResponse<AssignmentResponse> createAssignment(@RequestBody @Valid AssignmentCreationRequest request) {
        return ApiResponse.<AssignmentResponse>builder()
                .result(assignmentService.createAssignment(request))
                .build();
    }
    @PutMapping
    ApiResponse<AssignmentResponse> updateAssignment(@RequestBody @Valid AssignmentUpdateRequest request) {
        return ApiResponse.<AssignmentResponse>builder()
                .result(assignmentService.updateAssignment(request))
                .build();
    }


    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteQuestion(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ApiResponse.<Void>builder()
                .build();
    }
    @GetMapping("/{id}")
    public ApiResponse<AssignmentResponse> getAssignment( @PathVariable Long id) {
        return ApiResponse.<AssignmentResponse>builder()
                .result(assignmentService.getAssigmentById(id))
                .build();
    }
    @GetMapping
    public ApiResponse<Page<AssignmentResponse>> getAll(
            @ModelAttribute AssignmentFilterRequest filter,
            @PageableDefault(size = 10) Pageable pageable)
    {
        Page<AssignmentResponse> result = assignmentService.getAllAssignments(filter, pageable);
        return ApiResponse.<Page<AssignmentResponse>>builder()
                .result(result)
                .build();
    }

}
