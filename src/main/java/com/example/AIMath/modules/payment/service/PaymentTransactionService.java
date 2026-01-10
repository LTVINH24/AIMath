package com.example.AIMath.modules.payment.service;

import com.example.AIMath.modules.payment.dto.request.PaymentTransactionCreationRequest;
import com.example.AIMath.modules.payment.dto.response.PaymentTransactionResponse;
import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import com.example.AIMath.modules.payment.enums.PaymentStatus;
import com.example.AIMath.modules.payment.mapper.PaymentTransactionMapper;
import com.example.AIMath.modules.payment.repository.PaymentTransactionRepository;
import com.example.AIMath.modules.payment.service.share.PaymentGatewayFactory;
import com.example.AIMath.modules.payment.service.share.PaymentGatewayStrategy;
import com.example.AIMath.modules.paymentmethod.entity.PaymentMethod;
import com.example.AIMath.modules.paymentmethod.service.PaymentMethodService;
import com.example.AIMath.modules.paymentpackage.entity.PaymentPackage;
import com.example.AIMath.modules.paymentpackage.service.PaymentPackageService;
import com.example.AIMath.modules.token.service.TokenService;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PaymentTransactionService {
    PaymentTransactionRepository paymentTransactionRepository;
    PaymentPackageService paymentPackageService;
    PaymentMethodService paymentMethodService;
    HelperGetUser helperGetUser;
    PaymentGatewayFactory paymentGatewayFactory;
    PaymentTransactionMapper paymentTransactionMapper;
    TokenService tokenService;
    private static final SecureRandom RANDOM = new SecureRandom();

    @Transactional
    public PaymentTransactionResponse initiatePaymentTransaction(PaymentTransactionCreationRequest request)
    {
        paymentMethodService.checkPaymentMethodIsActive(request.getPaymentMethodId());
        paymentPackageService.checkPaymentPackageIsActive(request.getPackageId());
        PaymentPackage paymentPackage = paymentPackageService.getPaymentPackageOrThrow(request.getPackageId());
        PaymentMethod paymentMethod = paymentMethodService.getPaymentMethodOrThrow(request.getPaymentMethodId());
        UUID userId = helperGetUser.getCurrentUserId();
        String orderCode = generateOrderCode();
        PaymentTransaction paymentTransaction = PaymentTransaction.builder()
                .userId(userId)
                .orderCode(orderCode)
                .paymentPackage(paymentPackage)
                .amount(paymentPackage.getPrice())
                .tokenAmount(paymentPackage.getTokenAmount())
                .paymentMethod(paymentMethod)
                .status(PaymentStatus.PENDING)
                .build();
        PaymentGatewayStrategy strategy = paymentGatewayFactory.get(paymentMethod.getPaymentKey());
        String paymentUrl = strategy.createPayment(paymentTransaction);
        paymentTransaction.setPaymentUrl(paymentUrl);
        return paymentTransactionMapper.toPaymentTransactionResponse(
                paymentTransactionRepository.save(paymentTransaction)
        );
    }

    @Transactional
    public void handlePaymentWebhook(String paymentMethod,Object webhookData)
    {
        PaymentGatewayStrategy strategy = paymentGatewayFactory.get(paymentMethod);
        PaymentTransaction paymentTransaction = strategy.processWebhook(webhookData);
        if(paymentTransaction!=null&&paymentTransaction.getStatus().equals(PaymentStatus.SUCCESS))
        {
            UUID userId = paymentTransaction.getUserId();
            tokenService.processTokenTransactionForPayment(userId, paymentTransaction);
        }
    }
    private String generateOrderCode(){
        DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyMMddHHmmss");
        String time = LocalDateTime.now().format(FORMATTER);
        String randomStr = generateRandom();
        return time+randomStr;
    }
    private static String generateRandom()
    {
        return String.valueOf(RANDOM.nextInt(900) + 100);
    }
}
