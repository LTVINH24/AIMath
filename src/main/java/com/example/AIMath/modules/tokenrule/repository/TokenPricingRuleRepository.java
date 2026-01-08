package com.example.AIMath.modules.tokenrule.repository;

import com.example.AIMath.modules.tokenrule.entity.TokenPricingRule;
import com.example.AIMath.shared.enums.Feature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenPricingRuleRepository extends JpaRepository<TokenPricingRule, Long> {
    Optional<TokenPricingRule> findByFeatureNameAndAiModelId(Feature featureName, Long aiModel_id);
}
