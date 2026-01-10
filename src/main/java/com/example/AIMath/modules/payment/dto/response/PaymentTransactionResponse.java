package com.example.AIMath.modules.payment.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.Instant;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentTransactionResponse {
    Long id;
    String orderCode;
    String packageName;
    BigDecimal amount;
    long tokenAmount;
    String paymentMethodName;
    String paymentUrl;
    Instant createdAt;
    Instant updatedAt;
}
