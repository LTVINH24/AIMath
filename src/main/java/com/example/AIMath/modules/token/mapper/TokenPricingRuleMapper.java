package com.example.AIMath.modules.token.mapper;

import com.example.AIMath.modules.token.dto.request.TokenPricingRuleCreationRequest;
import com.example.AIMath.modules.token.dto.request.TokenPricingRuleUpdateRequest;
import com.example.AIMath.modules.token.dto.response.TokenPricingRuleResponse;
import com.example.AIMath.modules.token.entity.TokenPricingRule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
)
public interface TokenPricingRuleMapper {
    @Mapping(target="aiModel", ignore = true)
    void updateTokenPricingRule(@MappingTarget TokenPricingRule tokenPricingRule, TokenPricingRuleUpdateRequest request);
    @Mapping(target = "aiModelName", source = "aiModel.modelName")
    @Mapping(target = "aiModelId", source = "aiModel.id")
    TokenPricingRuleResponse toTokenPricingRuleResponse(TokenPricingRule tokenPricingRule);
    @Mapping(target="aiModel", ignore = true)
    TokenPricingRule toTokenPricingRule(TokenPricingRuleCreationRequest request);

}
