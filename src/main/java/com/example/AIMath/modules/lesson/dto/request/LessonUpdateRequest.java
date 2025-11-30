package com.example.AIMath.modules.lesson.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LessonUpdateRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long id;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long chapterId;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String name;
    String description;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Integer displayOrder;
    Boolean isActive;
    String thumbnailUrl;
}
