package com.example.AIMath.modules.payment.mapper;

import com.example.AIMath.modules.payment.dto.response.PaymentTransactionResponse;
import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PaymentTransactionMapper {
    PaymentTransactionResponse toPaymentTransactionResponse(PaymentTransaction paymentTransaction);
}
