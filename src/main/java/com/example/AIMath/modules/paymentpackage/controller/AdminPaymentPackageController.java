package com.example.AIMath.modules.paymentpackage.controller;

import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageCreationRequest;
import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageUpdateRequest;
import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageUpdateStatusRequest;
import com.example.AIMath.modules.paymentpackage.dto.response.PaymentPackageResponse;
import com.example.AIMath.modules.paymentpackage.service.PaymentPackageService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/payment-packages")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class AdminPaymentPackageController {
    PaymentPackageService paymentPackageService;
    @PutMapping("/{id}")
    ApiResponse<PaymentPackageResponse> updatePaymentPackage(@RequestBody @Valid PaymentPackageUpdateRequest request, @PathVariable Long id) {
        return ApiResponse.<PaymentPackageResponse>builder()
                .result(paymentPackageService.updatePaymentPackage(request, id))
                .build();
    }
    @PatchMapping("/{id}/status")
    ApiResponse<PaymentPackageResponse> changePaymentPackageStatus(@PathVariable Long id, @Valid @RequestBody PaymentPackageUpdateStatusRequest request) {
        return ApiResponse.<PaymentPackageResponse>builder()
                .result(paymentPackageService.updatePaymentPackageStatus(id, request))
                .build();
    }
    @GetMapping
    ApiResponse<List<PaymentPackageResponse>> getAllPaymentMethods() {
        return ApiResponse.<List<PaymentPackageResponse>>builder()
                .result(paymentPackageService.getAllPaymentPackages())
                .build();
    }
    @PostMapping()
    ApiResponse<PaymentPackageResponse> createPaymentPackage(@Valid @RequestBody PaymentPackageCreationRequest request) {
        return ApiResponse.<PaymentPackageResponse> builder()
                .result(paymentPackageService.createPaymentPackage(request))
                .build();
    }
}
