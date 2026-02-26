package com.example.AIMath.modules.token.dto.response;

import com.example.AIMath.modules.aimodel.dto.response.AIModelResponse;
import com.example.AIMath.modules.aimodel.entity.AIModel;
import com.example.AIMath.shared.enums.Feature;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TokenPricingRuleResponse {
    Long id;
    Long aiModelId;
    Feature featureName;
    String aiModelName;
    int tokenCost;
}
