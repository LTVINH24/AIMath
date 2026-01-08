package com.example.AIMath.modules.tokenrule.service;

import com.example.AIMath.modules.aimodel.entity.AIModel;
import com.example.AIMath.modules.aimodel.service.AIModelService;
import com.example.AIMath.modules.tokenrule.dto.request.TokenPricingRuleCreationRequest;
import com.example.AIMath.modules.tokenrule.dto.request.TokenPricingRuleUpdateRequest;
import com.example.AIMath.modules.tokenrule.dto.response.TokenPricingRuleResponse;
import com.example.AIMath.modules.tokenrule.entity.TokenPricingRule;
import com.example.AIMath.modules.tokenrule.mapper.TokenPricingRuleMapper;
import com.example.AIMath.modules.tokenrule.repository.TokenPricingRuleRepository;
import com.example.AIMath.shared.enums.Feature;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TokenPricingRuleService {
    TokenPricingRuleRepository tokenPricingRuleRepository;
    TokenPricingRuleMapper tokenPricingRuleMapper;
    AIModelService aIModelService;

    public TokenPricingRuleResponse createTokenPricingRule(TokenPricingRuleCreationRequest request)
    {
        checkExistenceByFeatureAndModel(request);
        AIModel aiModel = aIModelService.getAIModelOrThrow(request.getAiModelId());
        TokenPricingRule tokenPricingRule = tokenPricingRuleMapper.toTokenPricingRule(request);
        tokenPricingRule.setAiModel(aiModel);
        return tokenPricingRuleMapper.toTokenPricingRuleResponse(tokenPricingRuleRepository.save(tokenPricingRule));
    }

    @Transactional
    public TokenPricingRuleResponse updateTokenPricingRule(TokenPricingRuleUpdateRequest request, Long id)
    {
        AIModel aiModel = aIModelService.getAIModelOrThrow(request.getAiModelId());
        TokenPricingRule tokenPricingRule = getTokenPricingRuleOrThrow(id);
        tokenPricingRuleMapper.updateTokenPricingRule(tokenPricingRule, request);
        tokenPricingRule.setAiModel(aiModel);
        return tokenPricingRuleMapper.toTokenPricingRuleResponse(tokenPricingRule);
    }
    public List<TokenPricingRuleResponse> getAllTokenPricingRules() {
        return tokenPricingRuleRepository.findAll().stream()
                .map(tokenPricingRuleMapper::toTokenPricingRuleResponse)
                .toList();
    }
    private TokenPricingRule getTokenPricingRuleOrThrow(Long id){
        return tokenPricingRuleRepository.findById(id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
    private void checkExistenceByFeatureAndModel(TokenPricingRuleCreationRequest request){
        tokenPricingRuleRepository.findByFeatureNameAndAiModelId(request.getFeatureName(), request.getAiModelId())
                .ifPresent(rule -> {
                    throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS);
                });
    }
    public TokenPricingRule getTokenPricingRuleByFeatureAndModel(Feature feature, Long aiModel_id){
        return tokenPricingRuleRepository.findByFeatureNameAndAiModelId(feature, aiModel_id)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
    }
}
