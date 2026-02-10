package com.example.AIMath.modules.token.service;

import com.example.AIMath.modules.token.dto.TokenTransactionCreation;
import com.example.AIMath.modules.token.dto.request.TokenTransactionHistoryRequest;
import com.example.AIMath.modules.token.dto.response.TokenTransactionResponse;
import com.example.AIMath.modules.token.entity.TokenTransaction;
import com.example.AIMath.modules.token.mapper.TokenTransactionMapper;
import com.example.AIMath.modules.token.repository.TokenTransactionRepository;
import com.example.AIMath.shared.dto.InstantStartEndDate;
import com.example.AIMath.shared.helper.DateHelper;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TokenTransactionService {

    TokenTransactionRepository tokenTransactionRepository;
    TokenTransactionMapper tokenTransactionMapper;
    DateHelper dateHelper;
    HelperGetUser helperGetUser;

    public void createTokenTransaction(TokenTransactionCreation creation, Long balanceAfter) {
        TokenTransaction tokenTransaction = tokenTransactionMapper.toTokenTransaction(creation);
        tokenTransaction.setBalanceAfter(balanceAfter);
        tokenTransactionRepository.save(tokenTransaction);
    }
    public TokenTransaction getTokenTransactionByReferenceId(Long referenceId) {
        return tokenTransactionRepository.findByReferenceId(referenceId)
                .orElse(null);
    }
    public Page<TokenTransactionResponse> getTokenTransactionsHistory(TokenTransactionHistoryRequest request, Pageable pageable) {
        InstantStartEndDate date = dateHelper.convertToInstantStartEndDate(request.getStartDate(), request.getEndDate());
        UUID userId = helperGetUser.getCurrentUserId();
        return tokenTransactionRepository.findByUserIdAndCreatedAtBetweenOrderByCreatedAtDesc(userId,date.getStartDate(),date.getEndDate(),pageable)
                .map(tokenTransactionMapper::toTokenTransactionResponse);
    }
}
