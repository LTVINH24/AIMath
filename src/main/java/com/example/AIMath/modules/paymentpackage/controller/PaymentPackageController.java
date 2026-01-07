package com.example.AIMath.modules.paymentpackage.controller;

import com.example.AIMath.modules.paymentpackage.dto.response.PaymentPackageResponse;
import com.example.AIMath.modules.paymentpackage.service.PaymentPackageService;
import com.example.AIMath.shared.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/payment-packages")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class PaymentPackageController {
    PaymentPackageService aIModelService;
    @GetMapping
    ApiResponse<List<PaymentPackageResponse>> getAllAIModel() {
        return ApiResponse.<List<PaymentPackageResponse>>builder()
                .result(aIModelService.getAllPaymentPackagesForUser())
                .build();
    }
}
