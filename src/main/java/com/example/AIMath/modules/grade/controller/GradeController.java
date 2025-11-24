package com.example.AIMath.modules.grade.controller;

import com.example.AIMath.modules.grade.dto.response.GradeResponse;
import com.example.AIMath.modules.grade.service.GradeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    @GetMapping
    public List<GradeResponse> getAllGrades() {
        return gradeService.getAllGrades();
    }

    @GetMapping("/{id}")
    public GradeResponse getGrade(@PathVariable Long id) {
        return gradeService.getGrade(id);
    }
}
