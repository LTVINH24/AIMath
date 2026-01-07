package com.example.AIMath.modules.aimodel.controller;

import com.example.AIMath.modules.aimodel.dto.response.AIModelResponse;
import com.example.AIMath.modules.aimodel.dto.request.AIModelUpdateStatusRequest;
import com.example.AIMath.modules.aimodel.dto.request.AIModelUpdateRequest;
import com.example.AIMath.modules.aimodel.service.AIModelService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/ai-models")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminAIModelController {
    AIModelService aiModelService;
    @PutMapping("/{id}")
    ApiResponse<AIModelResponse> updateAIModel(@RequestBody @Valid AIModelUpdateRequest request, @PathVariable Long id) {
        return ApiResponse.<AIModelResponse>builder()
                .result(aiModelService.updateAIModel(request, id))
                .build();
    }
    @PatchMapping("/{id}/status")
    ApiResponse<AIModelResponse> changeAIModelStatus(@PathVariable Long id, @Valid @RequestBody AIModelUpdateStatusRequest request) {
        return ApiResponse.<AIModelResponse>builder()
                .result(aiModelService.updateAIModelStatus(id, request))
                .build();
    }
    @GetMapping
    ApiResponse<List<AIModelResponse>> getAllAIModel() {
        return ApiResponse.<List<AIModelResponse>>builder()
                .result(aiModelService.getAllAIModels())
                .build();
    }
}
