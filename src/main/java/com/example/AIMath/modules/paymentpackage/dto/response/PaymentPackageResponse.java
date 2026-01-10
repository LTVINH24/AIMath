package com.example.AIMath.modules.paymentpackage.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentPackageResponse {
    Long id;
    String packageKey;
    String packageName;
    long tokenAmount;
    BigDecimal price;
    String description;
    boolean active;
}
