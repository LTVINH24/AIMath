package com.example.AIMath.modules.paymentpackage.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentMethodUpdateRequest {
    String paymentName;
    String provider;
    String description;
    boolean active;
}
