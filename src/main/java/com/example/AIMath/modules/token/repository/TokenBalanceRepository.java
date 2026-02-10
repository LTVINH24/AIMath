package com.example.AIMath.modules.token.repository;

import com.example.AIMath.modules.token.entity.TokenBalance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TokenBalanceRepository extends JpaRepository<TokenBalance, UUID> {
}
