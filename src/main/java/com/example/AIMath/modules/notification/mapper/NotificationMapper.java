package com.example.AIMath.modules.notification.mapper;

import com.example.AIMath.modules.notification.dto.request.NotificationCreation;
import com.example.AIMath.modules.notification.dto.response.NotificationResponse;
import com.example.AIMath.modules.notification.entity.Notification;
import com.example.AIMath.modules.user.dto.request.UserCreationRequest;
import com.example.AIMath.modules.user.dto.request.UserUpdateRequest;
import com.example.AIMath.modules.user.dto.response.UserResponse;
import com.example.AIMath.modules.user.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;

@Mapper(componentModel = "spring")
public interface NotificationMapper {

    Notification toNotification(NotificationCreation notificationCreation);

    NotificationResponse toNotificationResponse(Notification notification);
}
