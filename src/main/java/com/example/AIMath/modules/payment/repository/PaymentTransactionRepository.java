package com.example.AIMath.modules.payment.repository;

import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction,Long> {
    Optional<PaymentTransaction> findByOrderCode(String orderCode);
    Page<PaymentTransaction> findAllByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(UUID userId, Instant startDate, Instant endDate, Pageable pageable);
}
