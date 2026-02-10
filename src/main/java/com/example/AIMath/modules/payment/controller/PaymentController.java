package com.example.AIMath.modules.payment.controller;


import com.example.AIMath.modules.payment.dto.request.PaymentTransactionCreationRequest;
import com.example.AIMath.modules.payment.dto.request.PaymentTransactionHistoryRequest;
import com.example.AIMath.modules.payment.dto.response.PaymentTransactionResponse;
import com.example.AIMath.modules.payment.service.PaymentTransactionService;
import com.example.AIMath.modules.paymentmethod.enums.PaymentMethodName;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.payos.model.webhooks.Webhook;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class PaymentController {
    PaymentTransactionService paymentTransactionService;
    @NonFinal
    @Value("${payment.sepay.apiKey}")
    private String sePayApiKey;
    @PostMapping("/create")
    public ApiResponse<PaymentTransactionResponse> createPayment(@RequestBody @Valid PaymentTransactionCreationRequest request)
    {
        return ApiResponse.<PaymentTransactionResponse> builder()
                .result(paymentTransactionService.initiatePaymentTransaction(request))
                .build();
    }
    @PostMapping("/webhook/sepay")
    public ResponseEntity<String> sepayWebhook(
            @RequestBody Map<String, Object> data,
            @RequestHeader (value = "Authorization") String authHeader)
    {
        if(authHeader == null|| !authHeader.equals(sePayApiKey))
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }
        paymentTransactionService.handlePaymentWebhook(PaymentMethodName.SEPAY.name(),  data);
        return ResponseEntity.ok("OK");
    }
    @PostMapping("/webhook/payos")
    public ResponseEntity<String> payOSWebhook(@RequestBody Webhook webhookBody)
    {
        try{
            paymentTransactionService.handlePaymentWebhook(PaymentMethodName.PAYOS.name(), webhookBody);
            return ResponseEntity.ok("OK");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Failed to process webhook");
        }
    }
    @GetMapping("/history")
    public ApiResponse<Page<PaymentTransactionResponse>> history(
            @ModelAttribute PaymentTransactionHistoryRequest request,
            @PageableDefault Pageable pageable)
    {
        return ApiResponse.<Page<PaymentTransactionResponse>> builder()
                .result(paymentTransactionService.getPaymentTransactionsHistory(request,pageable))
                .build();
    }
}
