package com.example.AIMath.modules.payment.service.share;


import com.example.AIMath.modules.paymentmethod.enums.PaymentMethodName;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
public class PaymentGatewayFactory {
    private final Map<String, PaymentGatewayStrategy> strategies;

    public PaymentGatewayFactory(List<PaymentGatewayStrategy> strategies) {
        this.strategies = strategies.stream().collect(Collectors.toMap(
                PaymentGatewayStrategy::getPaymentMethod,
                strategy -> strategy
        ));
    }
    public PaymentGatewayStrategy get(String paymentMethod) {
        return strategies.get(paymentMethod);
    }
}
