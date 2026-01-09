package com.example.AIMath.modules.token.service;

import com.example.AIMath.modules.token.dto.TokenTransactionCreation;
import com.example.AIMath.modules.token.dto.response.TokenTransactionResponse;
import com.example.AIMath.modules.token.entity.TokenTransaction;
import com.example.AIMath.modules.token.mapper.TokenTransactionMapper;
import com.example.AIMath.modules.token.repository.TokenTransactionRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TokenTransactionService {

    TokenTransactionRepository tokenTransactionRepository;
    TokenTransactionMapper tokenTransactionMapper;

    public void createTokenTransaction(TokenTransactionCreation creation, Long balanceAfter) {
        TokenTransaction tokenTransaction = tokenTransactionMapper.toTokenTransaction(creation);
        tokenTransaction.setBalanceAfter(balanceAfter);
        tokenTransactionRepository.save(tokenTransaction);
    }
    public TokenTransaction getTokenTransactionByReferenceId(Long referenceId) {
        return tokenTransactionRepository.findByReferenceId(referenceId)
                .orElse(null);
    }
}
