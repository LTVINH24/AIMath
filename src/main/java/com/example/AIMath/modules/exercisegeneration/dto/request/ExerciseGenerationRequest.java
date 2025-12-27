package com.example.AIMath.modules.exercisegeneration.dto.request;

import com.example.AIMath.modules.chatbot.enums.ModelName;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ExerciseGenerationRequest {
    String message;
    String semester;
    List<Long> chapterIds;
    List<Long> lessonIds;
    List<String> exerciseTypes;
    Integer durationMinutes;
    ModelName modelName;
}
