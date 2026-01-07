package com.example.AIMath.modules.exercisegeneration.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AIChapterRequest {
    String grade;
    String semester;
    String chapterName;
    List<String> exercise_types;
    List<String> lessons;
    String message;
}
