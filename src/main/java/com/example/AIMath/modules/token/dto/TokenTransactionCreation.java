package com.example.AIMath.modules.token.dto;

import com.example.AIMath.modules.token.enums.TransactionType;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TokenTransactionCreation {
    UUID userId;
    Long amount;
    TransactionType transactionType;
    Long referenceId;
    String referenceType;
}
