package com.example.AIMath.modules.paymentpackage.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentPackageResponse {
    String packageKey;
    String packageName;
    int tokenAmount;
    double price;
    String description;
    boolean active;
}
