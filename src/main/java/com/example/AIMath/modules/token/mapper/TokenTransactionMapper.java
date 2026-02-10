package com.example.AIMath.modules.token.mapper;

import com.example.AIMath.modules.token.dto.TokenTransactionCreation;
import com.example.AIMath.modules.token.dto.response.TokenTransactionResponse;
import com.example.AIMath.modules.token.entity.TokenTransaction;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TokenTransactionMapper {
    TokenTransactionResponse toTokenTransactionResponse(TokenTransaction tokenTransaction);

    TokenTransaction toTokenTransaction(TokenTransactionCreation creation);
}
