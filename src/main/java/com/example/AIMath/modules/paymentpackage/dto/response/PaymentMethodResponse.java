package com.example.AIMath.modules.paymentpackage.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class PaymentMethodResponse {
    String paymentKey;
    String paymentName;
    String provider;
    String description;
    boolean active;
}
