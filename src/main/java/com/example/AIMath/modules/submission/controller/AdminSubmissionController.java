package com.example.AIMath.modules.submission.controller;


import com.example.AIMath.modules.submission.dto.request.SubmissionCreationRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.service.SubmissionService;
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
public class AdminSubmissionController {
    SubmissionService submissionService;
    @PostMapping
    ApiResponse<SubmissionResponse> createAssignment(@RequestBody @Valid SubmissionCreationRequest request) {
        System.out.println(request.getName());
        return ApiResponse.<SubmissionResponse>builder()
                .result(submissionService.createAssignment(request))
                .build();
    }
    @PutMapping
    ApiResponse<SubmissionResponse> updateAssignment(@RequestBody @Valid AssignmentUpdateRequest request) {
        return ApiResponse.<SubmissionResponse>builder()
                .result(submissionService.updateAssignment(request))
                .build();
    }


    @DeleteMapping("/{id}")
    ApiResponse<Void> deleteQuestion(@PathVariable Long id) {
        submissionService.deleteAssignment(id);
        return ApiResponse.<Void>builder()
                .build();
    }
    @GetMapping
    public ApiResponse<Page<SubmissionResponse>> getAll(
            @ModelAttribute AssignmentFilterRequest filter,
            @PageableDefault(size = 10) Pageable pageable)
    {
        Page<SubmissionResponse> result = submissionService.getAllAssignments(filter, pageable);
        return ApiResponse.<Page<SubmissionResponse>>builder()
                .result(result)
                .build();
    }
}
