package com.example.AIMath.modules.paymentmethod.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentMethodResponse {
    Long id;
    String paymentKey;
    String paymentName;
    String provider;
    String description;
    boolean active;
}
