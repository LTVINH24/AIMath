package com.example.AIMath.modules.token.dto.response;

import com.example.AIMath.modules.token.enums.TransactionType;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TokenTransactionResponse {
    Long id;
    Long amount;
    Long balanceAfter;
    TransactionType transactionType;
    Long referenceId;
    String referenceType;
    String createdAt;
}
