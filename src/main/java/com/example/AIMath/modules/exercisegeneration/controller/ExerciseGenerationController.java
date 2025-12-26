package com.example.AIMath.modules.exercisegeneration.controller;

import com.example.AIMath.modules.assignment.dto.response.AssignmentResponse;
import com.example.AIMath.modules.exercisegeneration.dto.request.ExerciseGenerationRequest;
import com.example.AIMath.modules.exercisegeneration.service.ExerciseGenerationService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/generate-exercise")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class ExerciseGenerationController {

    ExerciseGenerationService exerciseGenerationService;
    @PostMapping
    public ApiResponse<AssignmentResponse> generateExercise(@Valid @RequestBody ExerciseGenerationRequest request)
    {
        return ApiResponse.<AssignmentResponse>builder()
                .result(exerciseGenerationService.generateExercise(request))
                .build();
    }
}
