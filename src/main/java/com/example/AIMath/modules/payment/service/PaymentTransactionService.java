package com.example.AIMath.modules.payment.service;

import com.example.AIMath.modules.notification.dto.request.NotificationCreation;
import com.example.AIMath.modules.notification.service.NotificationService;
import com.example.AIMath.modules.payment.dto.request.PaymentTransactionCreationRequest;
import com.example.AIMath.modules.payment.dto.request.PaymentTransactionHistoryRequest;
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
import com.example.AIMath.shared.dto.InstantStartEndDate;
import com.example.AIMath.shared.helper.DateHelper;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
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
    NotificationService notificationService;
    DateHelper dateHelper;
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
        if(paymentTransaction!=null)
        {
            if(paymentTransaction.getStatus().equals(PaymentStatus.SUCCESS))
            {
                tokenService.processTokenTransactionForPayment(paymentTransaction.getUserId(), paymentTransaction);
            }
            sendPaymentNotification(paymentTransaction);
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

    private void sendPaymentNotification(PaymentTransaction paymentTransaction)
    {
        String title;
        String body;
        String packageName = paymentTransaction.getPaymentPackage().getPackageName();
        long tokens = paymentTransaction.getPaymentPackage().getTokenAmount();
        if(paymentTransaction.getStatus()== PaymentStatus.SUCCESS){
            title = "Thanh toán thành công gói "+ packageName;
            body = String.format("Bạn đã nhận được %s Token. Cảm ơn bạn đã sử dụng dịch vụ!", tokens);
        }
        else{
            title = "Thanh toán thất bại gói "+ packageName;
            body = "Đã có lỗi xảy ra trong quá trình thanh toán. Vui lòng thử lại!. Liên hệ support nếu bạn cần trợ giúp.";
        }
        NotificationCreation creationRequest = NotificationCreation.builder()

                .userIds(List.of(paymentTransaction.getUserId()))
                .type("PAYMENT")
                .referenceId(paymentTransaction.getId())
                .title(title)
                .body(body)
                .build();
        notificationService.sendNotification(creationRequest);
    }
    public Page<PaymentTransactionResponse> getPaymentTransactionsHistory(PaymentTransactionHistoryRequest request, Pageable pageable)
    {
        InstantStartEndDate date = dateHelper.convertToInstantStartEndDate(request.getStartDate(),request.getEndDate());
        UUID userId = helperGetUser.getCurrentUserId();
        return paymentTransactionRepository.findAllByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(
                userId,
                date.getStartDate(),
                date.getEndDate(),
                pageable
        ).map(paymentTransactionMapper::toPaymentTransactionResponse);
    }
}
