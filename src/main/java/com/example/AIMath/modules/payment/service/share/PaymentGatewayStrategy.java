package com.example.AIMath.modules.payment.service.share;

import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import com.example.AIMath.modules.paymentmethod.enums.PaymentMethodName;

public interface PaymentGatewayStrategy {
    String createPayment(PaymentTransaction paymentTransaction);
    PaymentTransaction processWebhook(Object webhookData);
    String getPaymentMethod();
}
