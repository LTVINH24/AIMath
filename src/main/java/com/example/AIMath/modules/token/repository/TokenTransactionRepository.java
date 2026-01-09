package com.example.AIMath.modules.token.repository;

import com.example.AIMath.modules.token.entity.TokenTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TokenTransactionRepository extends JpaRepository<TokenTransaction, Long> {
    Optional<TokenTransaction> findByReferenceId(Long referenceId);
}
