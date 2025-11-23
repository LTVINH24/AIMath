package com.example.AIMath.modules.user.dto.request;


import jakarta.validation.constraints.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserCreationRequest {
    @Email(message = "INVALID_EMAIL")
    @NotBlank(message = "INVALID_EMAIL")
    String email;
    @Size(min = 6, message = "PASSWORD_INVALID")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]+$",
            message = "PASSWORD_INVALID"
    )
    String password;
    @Min(value = 1, message = "INVALID_GRADE")
    @Max(value = 5, message = "INVALID_GRADE")
    int grade;
    String fullName;
}
