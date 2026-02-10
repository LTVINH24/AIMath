package com.example.AIMath.modules.paymentpackage.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentPackageUpdateRequest {
    String packageKey;
    String packageName;
    int tokenAmount;
    double price;
    String description;
    boolean active;
}
