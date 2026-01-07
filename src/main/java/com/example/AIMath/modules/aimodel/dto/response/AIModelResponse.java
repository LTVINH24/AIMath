package com.example.AIMath.modules.aimodel.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class AIModelResponse {
    String modelKey;
    String modelName;
    String provider;
    String description;
    boolean active;
}
