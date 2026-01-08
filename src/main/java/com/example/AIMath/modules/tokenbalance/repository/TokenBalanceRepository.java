package com.example.AIMath.modules.tokenbalance.repository;

import com.example.AIMath.modules.tokenbalance.entity.TokenBalance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TokenBalanceRepository extends JpaRepository<TokenBalance, UUID> {
}
