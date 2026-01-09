package com.example.AIMath.modules.payment.repository;

import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction,Long> {
    Optional<PaymentTransaction> findByOrderCode(String orderCode);
}
