package com.example.AIMath.modules.lessoncontent.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LessonContentUpdateRequest {
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long id;
    @NotNull(message = "FIELD_CANNOT_BE_EMPTY")
    Long lessonId;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String contentType;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String contentUrl;
}
