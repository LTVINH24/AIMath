package com.example.AIMath.modules.grade.controller;

import com.example.AIMath.modules.grade.dto.request.GradeCreationRequest;
import com.example.AIMath.modules.grade.dto.request.GradeUpdateRequest;
import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.service.GradeService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/grades")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminGradeController {

    private final GradeService gradeService;

    @PostMapping
    public ApiResponse<GradeResponse> create(@RequestBody GradeCreationRequest request) {
        return ApiResponse.<GradeResponse>builder()
                .result(gradeService.createGrade(request))
                .build();
    }

    @PutMapping
    public ApiResponse<GradeResponse> update(@RequestBody GradeUpdateRequest request) {
        return ApiResponse.<GradeResponse>builder()
                .result(gradeService.updateGrade(request))
                .build();
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        gradeService.deleteGrade(id);
        return ApiResponse.<Void>builder()
                .build();
    }
    @GetMapping
    public ApiResponse<List<GradeResponse>> getAllGrades() {
        return ApiResponse.<List<GradeResponse>>builder()
                .result(gradeService.getAllGrades())
                .build();
    }
}
