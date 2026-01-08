package com.example.AIMath.modules.tokenbalance.controller;
import com.example.AIMath.modules.tokenbalance.service.TokenBalanceService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/token-balance")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class TokenBalanceController {
TokenBalanceService tokenBalanceService;
@GetMapping("/me")
    ApiResponse<Long> getTokenBalance() {
    return ApiResponse.<Long>builder()
            .result(tokenBalanceService.getTokenBalanceAmount())
            .build();
    }
}
