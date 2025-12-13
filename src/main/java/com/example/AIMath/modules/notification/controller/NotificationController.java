package com.example.AIMath.modules.notification.controller;
import com.example.AIMath.modules.notification.dto.response.NotificationResponse;
import com.example.AIMath.modules.notification.service.NotificationService;
import com.example.AIMath.modules.userdevice.dto.request.UserDeviceRegisterRequest;
import com.example.AIMath.modules.userdevice.service.UserDeviceService;
import com.example.AIMath.shared.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
public class NotificationController {
    UserDeviceService userDeviceService;
    NotificationService notificationService;
    @GetMapping
    public ApiResponse<Page<NotificationResponse>> getUserNotifications(
            @PageableDefault(size = 20,sort ="createdAt", direction = Sort.Direction.DESC) Pageable pageable)
    {
        return ApiResponse.<Page<NotificationResponse>>builder()
                .result(notificationService.getNotificationsForUser(pageable))
                .build();
    }
    @GetMapping("/unread")
    public ApiResponse<Long> getUnreadNotificationCount()
    {
        Long count = notificationService.countUnreadNotifications();
        return ApiResponse.<Long>builder()
                .result(count)
                .build();
    }
    @PutMapping("/read/{id}")
    public ApiResponse<Void> markNotificationAsRead(@PathVariable Long id)
    {
        notificationService.markReadNotifications(id);
        return ApiResponse.<Void>builder()
                .message("Notification marked as read")
                .build();
    }
    @PostMapping("/register-device")
    public ApiResponse<Void> registerDevice(@Valid  @RequestBody UserDeviceRegisterRequest request){
        userDeviceService.registerDevice(request);
        return ApiResponse.<Void>builder()
                .message("Device registered successfully")
                .build();
    }
}
