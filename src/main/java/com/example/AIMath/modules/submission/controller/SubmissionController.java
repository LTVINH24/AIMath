package com.example.AIMath.modules.submission.controller;

import com.example.AIMath.modules.submission.dto.request.SubmissionRequest;
import com.example.AIMath.modules.submission.dto.request.SubmissionStartRequest;
import com.example.AIMath.modules.submission.dto.response.SubmissionResponse;
import com.example.AIMath.modules.submission.dto.response.SubmissionStartResponse;
import com.example.AIMath.modules.submission.service.SubmissionService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class SubmissionController {
    SubmissionService submissionService;
    @PostMapping("/start" )
    ApiResponse<SubmissionStartResponse> startSubmission(@Valid @RequestBody SubmissionStartRequest request) {
        return ApiResponse.<SubmissionStartResponse>builder()
                .result(submissionService.createStartSubmission(request))
                .build();
    }
    @PostMapping("/submit" )
    ApiResponse<SubmissionResponse> submitSubmission(@Valid @RequestBody SubmissionRequest request) {
        return ApiResponse.<SubmissionResponse>builder()
                .result(submissionService.submitAssignment(request))
                .build();
    }
}
