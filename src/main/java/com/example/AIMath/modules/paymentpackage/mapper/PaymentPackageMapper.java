package com.example.AIMath.modules.paymentpackage.mapper;

import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageCreationRequest;
import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageUpdateRequest;
import com.example.AIMath.modules.paymentpackage.dto.response.PaymentPackageResponse;
import com.example.AIMath.modules.paymentpackage.entity.PaymentPackage;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PaymentPackageMapper {
    void updatePaymentPackage(@MappingTarget PaymentPackage paymentPackage, PaymentPackageUpdateRequest request);
    PaymentPackageResponse toPaymentPackageResponse(PaymentPackage paymentPackage);
    PaymentPackage toPaymentPackage(PaymentPackageCreationRequest request);

}
