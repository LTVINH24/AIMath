package com.example.AIMath.modules.payment.dto.request;


import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PaymentTransactionCreationRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long packageId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long paymentMethodId;
}
