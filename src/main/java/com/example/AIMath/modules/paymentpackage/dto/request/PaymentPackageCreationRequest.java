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
public class PaymentPackageCreationRequest {
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String packageKey;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String packageName;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    int tokenAmount;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    double price;
    String description;
    boolean active;
}
