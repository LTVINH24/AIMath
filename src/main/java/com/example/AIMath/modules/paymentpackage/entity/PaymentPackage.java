package com.example.AIMath.modules.paymentpackage.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "payment_packages")
public class PaymentPackage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "package_key", nullable = false)
    String packageKey;

    @Column(name = "package_name", nullable = false)
    String packageName;

    @Column(name = "token_amount", nullable = false)
    long tokenAmount;

    @Column(name = "price", nullable = false)
    BigDecimal price;

    @Column(name = "description", nullable = false)
    String description;

    @Column(name = "is_active", nullable = false)
    boolean active;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
