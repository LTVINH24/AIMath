package com.example.AIMath.modules.payment.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class PaymentTransactionHistoryRequest {
    LocalDate startDate;
    LocalDate endDate;
}
