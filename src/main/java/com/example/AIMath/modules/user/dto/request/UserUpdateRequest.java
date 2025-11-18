package com.example.AIMath.modules.user.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequest {
    @Min(value = 1, message = "INVALID_GRADE")
    @Max(value = 5, message = "INVALID_GRADE")
    int grade;
    String fullName;
}
