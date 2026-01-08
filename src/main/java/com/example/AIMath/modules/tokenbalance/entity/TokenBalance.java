package com.example.AIMath.modules.tokenbalance.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "user_token_balance")
public class TokenBalance {
    @Id
    @Column(name = "user_id", nullable = false)
    UUID userId;

    @Column(name = "token_balance", nullable = false)
    Long tokenBalance;

    @CreationTimestamp
    @Column(name="created_at", nullable = false,  updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name="updated_at")
    Instant updatedAt;
}
