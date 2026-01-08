package com.example.AIMath.modules.tokenbalance.service;

import com.example.AIMath.modules.tokenbalance.entity.TokenBalance;
import com.example.AIMath.modules.tokenbalance.repository.TokenBalanceRepository;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TokenBalanceService {
    TokenBalanceRepository tokenBalanceRepository;

    public void createInitialTokenBalanceForUser(UUID userId) {
        TokenBalance tokenBalance = TokenBalance.builder()
                .userId(userId)
                .tokenBalance(0L)
                .build();
        tokenBalanceRepository.save(tokenBalance);
    }
    public TokenBalance getTokenBalance(UUID userId) {
        return tokenBalanceRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
