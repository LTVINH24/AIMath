package com.example.AIMath.modules.aimodel.dto.response;

import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import java.time.Instant;

@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AIModelResponse {
    Long id;
    String modelKey;
    String modelName;
    String provider;
    String description;
    boolean active;
    Instant createdAt;
    Instant updatedAt;
}
