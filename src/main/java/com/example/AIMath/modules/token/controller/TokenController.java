package com.example.AIMath.modules.token.controller;

import com.example.AIMath.modules.token.dto.request.TokenTransactionHistoryRequest;
import com.example.AIMath.modules.token.dto.response.TokenPricingRuleResponse;
import com.example.AIMath.modules.token.dto.response.TokenTransactionResponse;
import com.example.AIMath.modules.token.service.TokenBalanceService;
import com.example.AIMath.modules.token.service.TokenPricingRuleService;
import com.example.AIMath.modules.token.service.TokenTransactionService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/token")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class TokenController {
    TokenPricingRuleService tokenPricingRuleService;
    TokenBalanceService tokenBalanceService;
    TokenTransactionService tokenTransactionService;
    @GetMapping("/token-pricing-rules")
    ApiResponse<List<TokenPricingRuleResponse>> getAll() {
        return ApiResponse.<List<TokenPricingRuleResponse>>builder()
                .result(tokenPricingRuleService.getAllTokenPricingRules())
                .build();
    }
    @GetMapping("/balance/me")
    ApiResponse<Long> getTokenBalance() {
        return ApiResponse.<Long>builder()
                .result(tokenBalanceService.getTokenBalanceAmount())
                .build();
    }
    @GetMapping("/token-transactions/history")
    ApiResponse<Page<TokenTransactionResponse>> getTokenTransactionHistory(
            @ModelAttribute TokenTransactionHistoryRequest request,
            @PageableDefault Pageable pageable
            ) {
        return ApiResponse.<Page<TokenTransactionResponse>>builder()
                .result(tokenTransactionService.getTokenTransactionsHistory(request, pageable))
                .build();
    }
}
