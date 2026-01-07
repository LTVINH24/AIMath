package com.example.AIMath.modules.paymentpackage.controller;

import com.example.AIMath.modules.paymentpackage.dto.response.PaymentMethodResponse;
import com.example.AIMath.modules.paymentpackage.service.PaymentMethodService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/payment-methods")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class PaymentMethodController {
    PaymentMethodService aIModelService;
    @GetMapping
    ApiResponse<List<PaymentMethodResponse>> getAllAIModel() {
        return ApiResponse.<List<PaymentMethodResponse>>builder()
                .result(aIModelService.getAllPaymentMethodsForUser())
                .build();
    }
}
