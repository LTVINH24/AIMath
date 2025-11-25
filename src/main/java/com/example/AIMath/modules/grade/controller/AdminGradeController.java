package com.example.AIMath.modules.grade.controller;

import com.example.AIMath.modules.grade.dto.request.GradeCreateRequest;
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
    public ApiResponse<GradeResponse> create(@RequestBody GradeCreateRequest request) {
        GradeResponse grade = gradeService.createGrade(request);
        return ApiResponse.<GradeResponse>builder()
                .code(1000)
                .message("Grade created successfully")
                .result(grade)
                .build();
    }

    @PatchMapping("/{id}")
    public ApiResponse<GradeResponse> update(@PathVariable Long id,
                                             @RequestBody GradeUpdateRequest request) {
        GradeResponse grade = gradeService.updateGrade(id, request);
        return ApiResponse.<GradeResponse>builder()
                .code(1000)
                .message("Grade updated successfully")
                .result(grade)
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        gradeService.deleteGrade(id);
        return ApiResponse.<Void>builder()
                .code(1000)
                .message("Grade deleted successfully")
                .build();
    }
}
