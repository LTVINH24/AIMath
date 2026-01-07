package com.example.AIMath.modules.paymentpackage.controller;

import com.example.AIMath.modules.paymentpackage.dto.request.PaymentMethodUpdateRequest;
import com.example.AIMath.modules.paymentpackage.dto.request.PaymentMethodUpdateStatusRequest;
import com.example.AIMath.modules.paymentpackage.dto.response.PaymentMethodResponse;
import com.example.AIMath.modules.paymentpackage.service.PaymentMethodService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/payment-methods")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminPaymentMethodController {
    PaymentMethodService paymentMethodService;
    @PutMapping("/{id}")
    ApiResponse<PaymentMethodResponse> updatePaymentMethod(@RequestBody @Valid PaymentMethodUpdateRequest request, @PathVariable Long id) {
        return ApiResponse.<PaymentMethodResponse>builder()
                .result(paymentMethodService.updatePaymentMethod(request, id))
                .build();
    }
    @PatchMapping("/{id}/status")
    ApiResponse<PaymentMethodResponse> changePaymentMethodStatus(@PathVariable Long id, @Valid @RequestBody PaymentMethodUpdateStatusRequest request) {
        return ApiResponse.<PaymentMethodResponse>builder()
                .result(paymentMethodService.updatePaymentMethodStatus(id, request))
                .build();
    }
    @GetMapping
    ApiResponse<List<PaymentMethodResponse>> getAllPaymentMethods() {
        return ApiResponse.<List<PaymentMethodResponse>>builder()
                .result(paymentMethodService.getAllPaymentMethods())
                .build();
    }
}
