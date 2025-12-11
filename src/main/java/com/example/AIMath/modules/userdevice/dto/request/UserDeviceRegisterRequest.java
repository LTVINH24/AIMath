package com.example.AIMath.modules.userdevice.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserDeviceRegisterRequest {
    String fcmToken;
    String deviceType;
}
