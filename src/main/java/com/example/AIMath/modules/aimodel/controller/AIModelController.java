package com.example.AIMath.modules.aimodel.controller;
import com.example.AIMath.modules.aimodel.dto.response.AIModelResponse;
import com.example.AIMath.modules.aimodel.service.AIModelService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ai-models")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class AIModelController {
    AIModelService aIModelService;
    @GetMapping
    ApiResponse<List<AIModelResponse>> getAllAIModel() {
        return ApiResponse.<List<AIModelResponse>>builder()
                .result(aIModelService.getAllAIModelsForUser())
                .build();
    }
}
