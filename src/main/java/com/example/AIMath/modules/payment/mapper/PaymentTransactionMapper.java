package com.example.AIMath.modules.payment.mapper;

import com.example.AIMath.modules.payment.dto.response.PaymentTransactionResponse;
import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PaymentTransactionMapper {
    @Mapping(target="packageName", source="paymentPackage.packageName")
    @Mapping(target="paymentMethodName", source="paymentMethod.paymentName")

    PaymentTransactionResponse toPaymentTransactionResponse(PaymentTransaction paymentTransaction);
}
