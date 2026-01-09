package com.example.AIMath.modules.payment.service.share;

import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import com.example.AIMath.modules.payment.enums.PaymentStatus;
import com.example.AIMath.modules.payment.repository.PaymentTransactionRepository;
import com.example.AIMath.modules.paymentmethod.enums.PaymentMethodName;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import vn.payos.PayOS;
import vn.payos.model.v2.paymentRequests.CreatePaymentLinkRequest;
import vn.payos.model.v2.paymentRequests.CreatePaymentLinkResponse;
import vn.payos.model.v2.paymentRequests.PaymentLinkItem;
import vn.payos.model.webhooks.Webhook;
import vn.payos.model.webhooks.WebhookData;
import java.math.BigDecimal;

@Component
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PayOsStrategy implements PaymentGatewayStrategy {
    @Value("${payment.payos.returnUrl}")
    String returnUrl;
    @Value("${payment.payos.cancelUrl}")
    String cancelUrl;

    final PaymentTransactionRepository paymentTransactionRepository;
    final PayOS payOS;
    public PayOsStrategy(
            PaymentTransactionRepository paymentTransactionRepository,
            @Value("${payment.payos.clientId}") String clientId,
            @Value("${payment.payos.apiKey}") String apiKey,
            @Value("${payment.payos.checkSumKey}") String checksumKey) {
        this.paymentTransactionRepository = paymentTransactionRepository;
        this.payOS = new PayOS(clientId, apiKey, checksumKey);
    }

    @Override
    public String createPayment(PaymentTransaction paymentTransaction) {
        try{
            PaymentLinkItem item = PaymentLinkItem.builder()
                    .name(paymentTransaction.getPaymentPackage().getPackageName())
                    .price(paymentTransaction.getAmount().longValue())
                    .quantity(1)
                    .build();
            CreatePaymentLinkRequest paymentRequest = CreatePaymentLinkRequest.builder()
                    .orderCode(Long.parseLong(paymentTransaction.getOrderCode()))
                    .amount(paymentTransaction.getAmount().longValue())
                    .description("PAY" + paymentTransaction.getOrderCode())
                    .returnUrl(returnUrl)
                    .cancelUrl(cancelUrl)
                    .item(item)
                    .build();

            CreatePaymentLinkResponse paymentLink = payOS.paymentRequests().create(paymentRequest);
            return  paymentLink.getCheckoutUrl();
        }
        catch (Exception e){
            System.out.println(e.getMessage());
            throw new AppException(ErrorCode.EXTERNAL_API_ERROR);
        }
    }

    @Override
    @Transactional
    public PaymentTransaction processWebhook(Object webhookData) {
        Webhook webhook = (Webhook) webhookData;
        try{
            WebhookData data = payOS.webhooks().verify(webhook);
            System.out.println(data);
            String orderCode = String.valueOf(data.getOrderCode());
            System.out.println(orderCode);

            BigDecimal amountIn = BigDecimal.valueOf(data.getAmount());
            PaymentTransaction paymentTransaction = getPaymentTransactionByOrderCode(orderCode);
            if(paymentTransaction.getStatus()== PaymentStatus.SUCCESS){
                return null;
            }
            if(paymentTransaction.getAmount().compareTo(amountIn) <=0) {
                paymentTransaction.setStatus(PaymentStatus.SUCCESS);
                paymentTransaction.setGatewayTransactionId(data.getPaymentLinkId());
            }
            else{
                paymentTransaction.setStatus(PaymentStatus.FAILED);
            }
            return paymentTransactionRepository.save(paymentTransaction);
        }
        catch (Exception e){
            throw new AppException(ErrorCode.EXTERNAL_API_ERROR);
        }
    }

    @Override
    public String getPaymentMethod() {
       return PaymentMethodName.PAYOS.name();
    }
    private PaymentTransaction getPaymentTransactionByOrderCode(String orderCode)
    {
        return paymentTransactionRepository.findByOrderCode(orderCode)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
