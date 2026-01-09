package com.example.AIMath.modules.payment.service.share;

import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import com.example.AIMath.modules.payment.enums.PaymentStatus;
import com.example.AIMath.modules.payment.repository.PaymentTransactionRepository;
import com.example.AIMath.modules.payment.service.PaymentTransactionService;
import com.example.AIMath.modules.paymentmethod.enums.PaymentMethodName;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Map;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SePayStrategy implements PaymentGatewayStrategy {
    @NonFinal
    @Value("${payment.sepay.url}")
    protected String sePayUrl;
    @NonFinal
    @Value("${payment.sepay.account}")
    protected String account;
    @NonFinal
    @Value("${payment.sepay.bank}")
    protected String bank;
    PaymentTransactionRepository paymentTransactionRepository;
    @Override
    public String createPayment(PaymentTransaction paymentTransaction) {
        return String.format("%s/img?acc=%s&bank=%s&amount=%s&des=%s",
                sePayUrl,account, bank, paymentTransaction.getAmount().intValue(), paymentTransaction.getOrderCode());
    }
    @Override
    @Transactional
    public PaymentTransaction processWebhook(Object webhookData) {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> data = mapper.convertValue(
                webhookData, new TypeReference<>() {
                }
        );
        String contentData = data.get("content").toString();
        int indexSpace = contentData.indexOf(" ");
        String content = indexSpace == -1 ? contentData : contentData.substring(0, indexSpace);
        BigDecimal amountIn = new BigDecimal(data.get("transferAmount").toString());
        PaymentTransaction paymentTransaction = getPaymentTransactionByOrderCode(content);
        if(paymentTransaction.getStatus()== PaymentStatus.SUCCESS) {
            return null;
        }
        if(paymentTransaction.getAmount().compareTo(amountIn) <=0) {
            paymentTransaction.setStatus(PaymentStatus.SUCCESS);
            paymentTransaction.setGatewayTransactionId(data.get("id").toString());
        }
        else{
            paymentTransaction.setStatus(PaymentStatus.FAILED);
        }
        return paymentTransactionRepository.save(paymentTransaction);
    }

    private PaymentTransaction getPaymentTransactionByOrderCode(String orderCode)
    {
        return paymentTransactionRepository.findByOrderCode(orderCode)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    @Override
    public String getPaymentMethod() {
        return PaymentMethodName.SEPAY.name();
    }
}
