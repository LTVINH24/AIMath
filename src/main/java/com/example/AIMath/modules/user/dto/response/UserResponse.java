package com.example.AIMath.modules.user.dto.response;

import com.example.AIMath.modules.user.enums.Role;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
     String email;
     int grade;
     String fullName;
     Role role;
     Instant createdAt;
}
