package com.example.AIMath.modules.aimodel.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AIModelResponse {
    String modelKey;
    String modelName;
    String provider;
    String description;
    boolean active;
}
