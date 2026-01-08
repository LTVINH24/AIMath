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
public class TokenPricingRuleCreationRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Feature featureName;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long aiModelId;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    int tokenCost;
}
