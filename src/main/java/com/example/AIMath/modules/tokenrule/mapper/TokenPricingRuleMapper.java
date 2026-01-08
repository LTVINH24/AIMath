package com.example.AIMath.modules.tokenrule.mapper;

import com.example.AIMath.modules.aimodel.mapper.AIModelMapper;
import com.example.AIMath.modules.tokenrule.dto.request.TokenPricingRuleCreationRequest;
import com.example.AIMath.modules.tokenrule.dto.request.TokenPricingRuleUpdateRequest;
import com.example.AIMath.modules.tokenrule.dto.response.TokenPricingRuleResponse;
import com.example.AIMath.modules.tokenrule.entity.TokenPricingRule;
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
    TokenPricingRuleResponse toTokenPricingRuleResponse(TokenPricingRule tokenPricingRule);
    @Mapping(target="aiModel", ignore = true)
    TokenPricingRule toTokenPricingRule(TokenPricingRuleCreationRequest request);

}
