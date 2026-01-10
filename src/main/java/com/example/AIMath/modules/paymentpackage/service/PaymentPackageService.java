package com.example.AIMath.modules.paymentpackage.service;

import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageCreationRequest;
import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageUpdateRequest;
import com.example.AIMath.modules.paymentpackage.dto.request.PaymentPackageUpdateStatusRequest;
import com.example.AIMath.modules.paymentpackage.dto.response.PaymentPackageResponse;
import com.example.AIMath.modules.paymentpackage.entity.PaymentPackage;
import com.example.AIMath.modules.paymentpackage.mapper.PaymentPackageMapper;
import com.example.AIMath.modules.paymentpackage.repository.PaymentPackageRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PaymentPackageService {
    PaymentPackageRepository paymentPackageRepository;
    PaymentPackageMapper paymentPackageMapper;

    public PaymentPackageResponse createPaymentPackage(PaymentPackageCreationRequest request)
    {
        PaymentPackage paymentPackage = paymentPackageMapper.toPaymentPackage(request);
        return paymentPackageMapper.toPaymentPackageResponse(paymentPackageRepository.save(paymentPackage));
    }

    @Transactional
    public PaymentPackageResponse updatePaymentPackage(PaymentPackageUpdateRequest request, Long id)
    {
        PaymentPackage paymentPackage = getPaymentPackageOrThrow(id);
        paymentPackageMapper.updatePaymentPackage(paymentPackage, request);
        return paymentPackageMapper.toPaymentPackageResponse(paymentPackage);
    }
    @Transactional
    public PaymentPackageResponse updatePaymentPackageStatus(Long id, PaymentPackageUpdateStatusRequest request)
    {
        PaymentPackage paymentPackage = getPaymentPackageOrThrow(id);
        paymentPackage.setActive(request.isActive());
        return paymentPackageMapper.toPaymentPackageResponse(paymentPackage);
    }
    public List<PaymentPackageResponse> getAllPaymentPackages()
    {
        return paymentPackageRepository.findAll().stream()
                .map(paymentPackageMapper::toPaymentPackageResponse)
                .toList();
    }
    public List<PaymentPackageResponse> getAllPaymentPackagesForUser()
    {
        return paymentPackageRepository.findAllByActiveTrue().stream()
                .map(paymentPackageMapper::toPaymentPackageResponse)
                .toList();
    }
    public PaymentPackage getPaymentPackageOrThrow(Long id){
        return paymentPackageRepository.findById(id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    public void checkPaymentPackageIsActive(Long id){
        PaymentPackage paymentPackage = getPaymentPackageOrThrow(id);
        if(!paymentPackage.isActive()){
            throw new AppException(ErrorCode.RESOURCE_IS_INACTIVE);
        }
    }
}
