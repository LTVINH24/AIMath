package com.example.AIMath.modules.tokenrule.dto.request;

import com.example.AIMath.shared.enums.Feature;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TokenPricingRuleUpdateRequest {
    Feature featureName;
    Long aiModelId;
    int tokenCost;
}
