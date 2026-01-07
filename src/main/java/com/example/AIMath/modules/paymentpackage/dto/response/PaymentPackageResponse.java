package com.example.AIMath.modules.paymentpackage.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class PaymentPackageResponse {
    String packageKey;
    String packageName;
    int tokenAmount;
    double price;
    String description;
    boolean active;
}
