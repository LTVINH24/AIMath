package com.example.AIMath.dto.response;

import com.example.AIMath.enums.Role;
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
     String avatarUrl;
     Role role;
     Instant createdAt;
}
