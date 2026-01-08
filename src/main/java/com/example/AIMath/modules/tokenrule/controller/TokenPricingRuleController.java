package com.example.AIMath.modules.tokenrule.controller;

import com.example.AIMath.modules.tokenrule.dto.response.TokenPricingRuleResponse;
import com.example.AIMath.modules.tokenrule.service.TokenPricingRuleService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/token-pricing-rules")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class TokenPricingRuleController {
    TokenPricingRuleService tokenPricingRuleService;
    @GetMapping
    ApiResponse<List<TokenPricingRuleResponse>> getAll() {
        return ApiResponse.<List<TokenPricingRuleResponse>>builder()
                .result(tokenPricingRuleService.getAllTokenPricingRules())
                .build();
    }
}
