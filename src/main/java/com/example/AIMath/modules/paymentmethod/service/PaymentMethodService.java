package com.example.AIMath.modules.paymentmethod.service;

import com.example.AIMath.modules.paymentmethod.dto.request.PaymentMethodUpdateStatusRequest;
import com.example.AIMath.modules.paymentmethod.dto.request.PaymentMethodUpdateRequest;
import com.example.AIMath.modules.paymentmethod.dto.response.PaymentMethodResponse;
import com.example.AIMath.modules.paymentmethod.entity.PaymentMethod;
import com.example.AIMath.modules.paymentmethod.mapper.PaymentMethodMapper;
import com.example.AIMath.modules.paymentmethod.repository.PaymentMethodRepository;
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
public class PaymentMethodService {
    PaymentMethodRepository paymentMethodRepository;
    PaymentMethodMapper paymentMethodMapper;
    @Transactional
    public PaymentMethodResponse updatePaymentMethod(PaymentMethodUpdateRequest request, Long id)
    {
        PaymentMethod paymentMethod = getPaymentMethodOrThrow(id);
        paymentMethodMapper.updatePaymentMethod(paymentMethod, request);
        return paymentMethodMapper.toPaymentMethodResponse(paymentMethod);
    }
    @Transactional
    public PaymentMethodResponse updatePaymentMethodStatus(Long id, PaymentMethodUpdateStatusRequest request)
    {
        PaymentMethod paymentMethod = getPaymentMethodOrThrow(id);
        paymentMethod.setActive(request.isActive());
        return paymentMethodMapper.toPaymentMethodResponse(paymentMethod);
    }
    public List<PaymentMethodResponse> getAllPaymentMethods()
    {
        return paymentMethodRepository.findAll().stream()
                .map(paymentMethodMapper::toPaymentMethodResponse)
                .toList();
    }
    public List<PaymentMethodResponse> getAllPaymentMethodsForUser()
    {
        return paymentMethodRepository.findAllByActiveTrue().stream()
                .map(paymentMethodMapper::toPaymentMethodResponse)
                .toList();
    }
    public PaymentMethod getPaymentMethodOrThrow(Long id){
        return paymentMethodRepository.findById(id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    public void checkPaymentMethodIsActive(Long id){
        PaymentMethod paymentMethod = getPaymentMethodOrThrow(id);
        if(!paymentMethod.isActive()){
            throw new AppException(ErrorCode.RESOURCE_IS_INACTIVE);
        }
    }
}
