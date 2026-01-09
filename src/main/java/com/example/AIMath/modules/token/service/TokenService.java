package com.example.AIMath.modules.token.service;

import com.example.AIMath.modules.aimodel.entity.AIModel;
import com.example.AIMath.modules.aimodel.service.AIModelService;
import com.example.AIMath.modules.chatbot.enums.ModelName;
import com.example.AIMath.modules.payment.entity.PaymentTransaction;
import com.example.AIMath.modules.token.dto.TokenTransactionCreation;
import com.example.AIMath.modules.token.entity.TokenBalance;
import com.example.AIMath.modules.token.entity.TokenTransaction;
import com.example.AIMath.modules.token.enums.TransactionType;
import com.example.AIMath.shared.enums.Feature;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TokenService {

    TokenBalanceService tokenBalanceService;
    TokenTransactionService tokenTransactionService;
    TokenPricingRuleService tokenPricingRuleService;
    AIModelService aiModelService;
    @Transactional
    public void processTokenTransactionForAIFeature(UUID userId, Feature feature, ModelName modelName) {
        AIModel aiModel = aiModelService.getAIModelByModelKey(modelName.name());
        long amount = tokenPricingRuleService.getTokenPricingRuleByFeatureAndModel(feature, aiModel.getId()).getTokenCost();
        TokenTransactionCreation creation = TokenTransactionCreation.builder().
                userId(userId).
                amount(-amount).
                transactionType(TransactionType.USAGE).
                referenceId(aiModel.getId()).
                referenceType(feature.name()).
                build();
        TokenBalance tokenBalance= tokenBalanceService.updateTokenBalance(userId, creation.getAmount());
        tokenTransactionService.createTokenTransaction(creation, tokenBalance.getTokenBalance());
    }
    @Transactional
    public void processTokenTransactionForPayment(UUID userId, PaymentTransaction paymentTransaction) {
        TokenTransaction exitingTransaction = tokenTransactionService.getTokenTransactionByReferenceId(paymentTransaction.getId());
        if(exitingTransaction != null) return;
        TokenTransactionCreation creation = TokenTransactionCreation.builder()
                .userId(userId)
                .amount(paymentTransaction.getTokenAmount())
                .transactionType(TransactionType.DEPOSIT)
                .referenceId(paymentTransaction.getId())
                .referenceType("PAYMENT_TRANSACTION")
                .build();
        TokenBalance tokenBalance= tokenBalanceService.updateTokenBalance(userId, creation.getAmount());
        tokenTransactionService.createTokenTransaction(creation, tokenBalance.getTokenBalance());
    }

    public void checkSufficientTokensWithFeature(UUID userId, Feature feature, ModelName modelName) {
        AIModel aiModel = aiModelService.getAIModelByModelKey(modelName.name());
        Long requiredTokes = tokenPricingRuleService.getTokenPricingRuleByFeatureAndModel(feature, aiModel.getId()).getTokenCost();
        boolean hasSufficientTokens = tokenBalanceService.checkSufficientTokens(userId, requiredTokes);
        if(!hasSufficientTokens){
            throw new AppException(ErrorCode.INSUFFICIENT_TOKENS);
        }
    }



}
