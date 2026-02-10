package com.example.AIMath.modules.paymentpackage.repository;

import com.example.AIMath.modules.paymentpackage.entity.PaymentPackage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentPackageRepository extends JpaRepository<PaymentPackage, Long> {
    List<PaymentPackage> findAllByActiveTrue();
}
