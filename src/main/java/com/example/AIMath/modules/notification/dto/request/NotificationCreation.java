package com.example.AIMath.modules.notification.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class NotificationCreation {
    List<UUID> userIds;
    @NotBlank(message = "FIELD_CANNOT_BE_EMPTY")
    String title;
    String body;
    String imageUrl;
    String type;
    Long referenceId;
}
