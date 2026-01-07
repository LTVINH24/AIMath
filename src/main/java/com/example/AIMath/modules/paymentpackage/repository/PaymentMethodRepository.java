package com.example.AIMath.modules.paymentpackage.repository;

import com.example.AIMath.modules.paymentpackage.entity.PaymentMethod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentMethodRepository extends JpaRepository<PaymentMethod, Long> {
    List<PaymentMethod> findAllByActiveTrue();
}
