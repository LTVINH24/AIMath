package com.example.AIMath.modules.paymentpackage.mapper;

import com.example.AIMath.modules.paymentpackage.dto.request.PaymentMethodUpdateRequest;
import com.example.AIMath.modules.paymentpackage.dto.response.PaymentMethodResponse;
import com.example.AIMath.modules.paymentpackage.entity.PaymentMethod;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PaymentMethodMapper {
    void updatePaymentMethod(@MappingTarget PaymentMethod paymentMethod, PaymentMethodUpdateRequest request);
    PaymentMethodResponse toPaymentMethodResponse(PaymentMethod paymentMethod);
}
