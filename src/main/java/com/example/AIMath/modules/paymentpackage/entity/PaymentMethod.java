package com.example.AIMath.modules.paymentpackage.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "payment_methods")
public class PaymentMethod {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(name = "payment_key", nullable = false)
    String paymentKey;

    @Column(name = "payment_name", nullable = false)
    String paymentName;

    @Column(name = "provider", nullable = false)
    String provider;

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
