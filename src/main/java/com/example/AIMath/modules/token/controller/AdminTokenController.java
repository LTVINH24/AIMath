package com.example.AIMath.modules.token.controller;

import com.example.AIMath.modules.token.dto.request.TokenPricingRuleCreationRequest;
import com.example.AIMath.modules.token.dto.request.TokenPricingRuleUpdateRequest;
import com.example.AIMath.modules.token.dto.response.TokenPricingRuleResponse;
import com.example.AIMath.modules.token.service.TokenPricingRuleService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/token")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminTokenController {
    TokenPricingRuleService tokenPricingRuleService;
    @PutMapping("/token-pricing-rules/{id}")
    ApiResponse<TokenPricingRuleResponse> updateTokenPricingRule(@RequestBody @Valid TokenPricingRuleUpdateRequest request, @PathVariable Long id) {
        return ApiResponse.<TokenPricingRuleResponse>builder()
                .result(tokenPricingRuleService.updateTokenPricingRule(request, id))
                .build();
    }


    @PostMapping("/token-pricing-rules")
    ApiResponse<TokenPricingRuleResponse> createTokenPricingRule(@Valid @RequestBody TokenPricingRuleCreationRequest request) {
        return ApiResponse.<TokenPricingRuleResponse> builder()
                .result(tokenPricingRuleService.createTokenPricingRule(request))
                .build();
    }
}
