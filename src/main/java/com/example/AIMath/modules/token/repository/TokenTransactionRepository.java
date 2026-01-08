package com.example.AIMath.modules.token.repository;

import com.example.AIMath.modules.token.entity.TokenBalance;
import com.example.AIMath.modules.token.entity.TokenTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TokenTransactionRepository extends JpaRepository<TokenTransaction, Long> {

}
