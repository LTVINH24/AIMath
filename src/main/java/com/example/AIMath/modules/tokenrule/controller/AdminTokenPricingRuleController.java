package com.example.AIMath.modules.tokenrule.controller;

import com.example.AIMath.modules.tokenrule.dto.request.TokenPricingRuleCreationRequest;
import com.example.AIMath.modules.tokenrule.dto.request.TokenPricingRuleUpdateRequest;
import com.example.AIMath.modules.tokenrule.dto.response.TokenPricingRuleResponse;
import com.example.AIMath.modules.tokenrule.service.TokenPricingRuleService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/token-pricing-rules")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminTokenPricingRuleController {
    TokenPricingRuleService tokenPricingRuleService;
    @PutMapping("/{id}")
    ApiResponse<TokenPricingRuleResponse> updateTokenPricingRule(@RequestBody @Valid TokenPricingRuleUpdateRequest request, @PathVariable Long id) {
        return ApiResponse.<TokenPricingRuleResponse>builder()
                .result(tokenPricingRuleService.updateTokenPricingRule(request, id))
                .build();
    }


    @PostMapping()
    ApiResponse<TokenPricingRuleResponse> createTokenPricingRule(@Valid @RequestBody TokenPricingRuleCreationRequest request) {
        return ApiResponse.<TokenPricingRuleResponse> builder()
                .result(tokenPricingRuleService.createTokenPricingRule(request))
                .build();
    }
}
