package com.example.AIMath.modules.token.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class TokenTransactionHistoryRequest {
    LocalDate startDate;
    LocalDate endDate;
}
