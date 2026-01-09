package com.example.AIMath.modules.payment.entity;

import com.example.AIMath.modules.payment.enums.PaymentStatus;
import com.example.AIMath.modules.paymentmethod.entity.PaymentMethod;
import com.example.AIMath.modules.paymentpackage.entity.PaymentPackage;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "payment_transactions")
public class PaymentTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "user_id", nullable = false)
    UUID userId;

    @Column(name = "order_code", nullable = false, unique = true)
    String orderCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_package_id", nullable = false)
    PaymentPackage paymentPackage;

    @Column(name = "amount", nullable = false)
    BigDecimal amount;

    @Column(name = "token_amount", nullable = false)
    long tokenAmount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payment_method_id", nullable = false)
    PaymentMethod paymentMethod;

    @Column(name = "gateway_transaction_id", nullable = false)
    String gatewayTransactionId;

    @Column(name = "payment_url", nullable = false)
    String paymentUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    PaymentStatus status;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
