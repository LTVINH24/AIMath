package com.example.AIMath.modules.grade.controller;

import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.service.GradeService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    @GetMapping
    public ApiResponse<List<GradeResponse>> getAllGrades() {
        return ApiResponse.<List<GradeResponse>>builder()
                .result(gradeService.getAllGrades())
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<GradeResponse> getGrade(@PathVariable Long id) {
        return ApiResponse.<GradeResponse>builder()
                .result(gradeService.getGrade(id))
                .build();
    }
}
