package com.example.AIMath.modules.grade.controller;

import com.example.AIMath.modules.grade.dto.request.GradeCreationRequest;
import com.example.AIMath.modules.grade.dto.request.GradeUpdateRequest;
import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.service.GradeService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/grades")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminGradeController {

    private final GradeService gradeService;

    @PostMapping
    public ApiResponse<GradeResponse> create(@RequestBody GradeCreationRequest request) {
        System.out.println(request);
        return ApiResponse.<GradeResponse>builder()
                .message("Grade created successfully")
                .result(gradeService.createGrade(request))
                .build();
    }

    @PatchMapping("/{id}")
    public ApiResponse<GradeResponse> update(@PathVariable Long id,
                                             @RequestBody GradeUpdateRequest request) {
        return ApiResponse.<GradeResponse>builder()
                .message("Grade updated successfully")
                .result(gradeService.updateGrade(id, request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        gradeService.deleteGrade(id);
        return ApiResponse.<Void>builder()
                .message("Grade deleted successfully")
                .build();
    }
}
