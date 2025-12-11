package com.example.AIMath.modules.notification.controller;

import com.example.AIMath.modules.notification.dto.request.NotificationCreation;
import com.example.AIMath.modules.notification.service.NotificationService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/notifications")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@PreAuthorize("hasRole('ADMIN')")
public class NotificationAdminController {
    NotificationService notificationService;
    @PostMapping("/send")
    public ApiResponse<Void> sendNotification (@Valid @RequestBody NotificationCreation request){
        notificationService.sendNotification(request);
        return ApiResponse.<Void>builder()
                .message("Notification has been sent")
                .build();
    }

}
