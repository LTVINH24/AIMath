package com.example.AIMath.modules.paymentmethod.mapper;

import com.example.AIMath.modules.paymentmethod.dto.request.PaymentMethodUpdateRequest;
import com.example.AIMath.modules.paymentmethod.dto.response.PaymentMethodResponse;
import com.example.AIMath.modules.paymentmethod.entity.PaymentMethod;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PaymentMethodMapper {
    void updatePaymentMethod(@MappingTarget PaymentMethod paymentMethod, PaymentMethodUpdateRequest request);
    PaymentMethodResponse toPaymentMethodResponse(PaymentMethod paymentMethod);
}
