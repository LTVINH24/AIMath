package com.example.AIMath.modules.notification.controller;

import com.example.AIMath.modules.userdevice.dto.request.UserDeviceRegisterRequest;
import com.example.AIMath.modules.userdevice.entity.UserDevice;
import com.example.AIMath.modules.userdevice.service.UserDeviceService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class NotificationController {
    UserDeviceService userDeviceService;
    @PostMapping("/register-device")
    public ApiResponse<Void> registerDevice(@Valid  @RequestBody UserDeviceRegisterRequest request){
        userDeviceService.registerDevice(request);
        return ApiResponse.<Void>builder()
                .build();
    }
}
