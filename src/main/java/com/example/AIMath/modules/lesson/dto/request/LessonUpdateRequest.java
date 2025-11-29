package com.example.AIMath.modules.lesson.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LessonUpdateRequest {
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    Long id;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    Long chapterId;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String name;
    String description;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
}
