package com.example.AIMath.modules.grade.controller;

import com.example.AIMath.modules.grade.dto.request.GradeCreateRequest;
import com.example.AIMath.modules.grade.dto.request.GradeUpdateRequest;
import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.service.GradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/grades")
@RequiredArgsConstructor
public class AdminGradeController {

    private final GradeService gradeService;

    @PostMapping
    public GradeResponse create(@RequestBody GradeCreateRequest request) {
        return gradeService.createGrade(request);
    }

    @PatchMapping("/{id}")
    public GradeResponse update(@PathVariable Long id,
                                @RequestBody GradeUpdateRequest request) {
        return gradeService.updateGrade(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        gradeService.deleteGrade(id);
    }
}
