package com.example.AIMath.modules.aimodel.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AIModelUpdateRequest {
    Long id;
    String modelName;
    String provider;
    String description;
    boolean isActive;
}
