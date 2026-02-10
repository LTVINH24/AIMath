package com.example.AIMath.modules.token.repository;

import com.example.AIMath.modules.token.entity.TokenTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

public interface TokenTransactionRepository extends JpaRepository<TokenTransaction, Long> {
    Optional<TokenTransaction> findByReferenceId(Long referenceId);
    Page<TokenTransaction> findByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(UUID userId, Instant startDate, Instant endDate, Pageable pageable);
}
