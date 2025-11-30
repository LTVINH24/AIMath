package com.example.AIMath.modules.lessoncontent.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LessonContentResponse {
    Long id;
    Long lessonId;
    String contentType;
    String contentUrl;
}
