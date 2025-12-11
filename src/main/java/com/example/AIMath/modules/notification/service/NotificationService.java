package com.example.AIMath.modules.notification.service;

import com.example.AIMath.modules.notification.dto.request.NotificationCreation;
import com.example.AIMath.modules.notification.dto.response.NotificationResponse;
import com.example.AIMath.modules.notification.entity.Notification;
import com.example.AIMath.modules.notification.mapper.NotificationMapper;
import com.example.AIMath.modules.notification.repository.NotificationRepository;
import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.modules.user.service.UserService;
import com.example.AIMath.modules.userdevice.entity.UserDevice;
import com.example.AIMath.modules.userdevice.service.UserDeviceService;
import com.example.AIMath.shared.exception.AppException;
import com.example.AIMath.shared.exception.ErrorCode;
import com.example.AIMath.shared.helper.HelperGetUser;
import com.google.firebase.messaging.*;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Slf4j

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class NotificationService {
    UserService userService;
    NotificationMapper notificationMapper;
    NotificationRepository notificationRepository;
    UserDeviceService userDeviceService;
    FirebaseMessaging firebaseMessaging;
    HelperGetUser helperGetUser;
    @Async
    public void sendNotification(NotificationCreation creation)
    {
        try{
            saveNotificationRecord(creation);
            List<UserDevice> userDevices = userDeviceService.getAllUserDevicesByUserIds(creation.getUserIds());
            if(userDevices.isEmpty()) return;
            List<String> tokens = userDevices.stream()
                    .map(UserDevice::getFcmToken)
                    .distinct()
                    .toList();
            int batchSize = 500;
            for (int i =0; i<tokens.size();i+=batchSize)
            {
                int end = Math.min(i+batchSize, tokens.size());
                List<String> tokenBatch = tokens.subList(i, end);
                sendBatchToFCM(tokenBatch, creation);
            }
        }
        catch(Exception ex)
        {
            log.error("Error sending notification for user");
        }
    }

    public Page<NotificationResponse> getNotificationsForUser(Pageable pageable)
    {
        UUID currentUserId = helperGetUser.getCurrentUserId();
        Page<Notification> page = notificationRepository.findByUserIdOrderByCreatedAtDesc(currentUserId, pageable);
        return page.map(notificationMapper::toNotificationResponse);
    }
    public Long countUnreadNotifications()
    {
        UUID currentUserId = helperGetUser.getCurrentUserId();
        return notificationRepository.countByUserIdAndIsReadFalse(currentUserId);
    }
    @Transactional
    public void markReadNotifications(Long id)
    {
        UUID currentUserId = helperGetUser.getCurrentUserId();
        Notification notification = notificationRepository.findByIdAndUserId(id, currentUserId)
                .orElseThrow(()-> new AppException(ErrorCode.RESOURCE_NOT_FOUND));
        if(!notification.getIsRead())
        {
            notification.setIsRead(true);
        }

    }
    private void sendBatchToFCM(List<String> tokens, NotificationCreation creation)
    {
        if(tokens.isEmpty()) return;
        MulticastMessage.Builder messageBuilder = createMulticastMessage(tokens, creation);
        try {
            BatchResponse response = firebaseMessaging.sendEachForMulticast(messageBuilder.build());
            removeInvalidTokens(response, tokens);
        }
        catch(Exception ex)
        {
            log.error("Error sending notification for list user");
        }
    }
    private void saveNotificationRecord(NotificationCreation creation)
    {
        List<User> users = userService.getUsersByIds(creation.getUserIds());
        List<Notification> notifications = users.stream()
                .map(user->{
                    Notification notification = notificationMapper.toNotification(creation);
                    notification.setUser(user);
                    return notification;
                }).toList();
        notificationRepository.saveAll(notifications);
    }
    private MulticastMessage.Builder createMulticastMessage(List<String> tokens, NotificationCreation creation)
    {
        return MulticastMessage.builder()
                .addAllTokens(tokens)
                .setNotification(com.google.firebase.messaging.Notification.builder()
                        .setTitle(creation.getTitle())
                        .setBody(creation.getBody())
                        .setImage(creation.getImageUrl())
                        .build()
                )
                .putData("type",creation.getType())
                .putData("referenceId",creation.getReferenceId()!=null ? creation.getReferenceId().toString() : "")
                .putData("click_action", "FLUTTER_NOTIFICATION_CLICK")
                .putData("image", creation.getImageUrl() != null ? creation.getImageUrl() : "")
                .setAndroidConfig(getAndroidConfig())
                .setApnsConfig(getApnsConfig(creation.getImageUrl()))
                ;
    }

    private ApnsConfig getApnsConfig(String imageUrl)
    {
        Aps.Builder apsBuilder = Aps.builder()
                .setSound("default");
        ApnsConfig.Builder apnsBuilder = ApnsConfig.builder();
        if(imageUrl!=null && !imageUrl.isEmpty())
        {
            apsBuilder.setMutableContent(true);
            apnsBuilder.setFcmOptions(ApnsFcmOptions.builder()
                    .setImage(imageUrl)
                    .build());
        }
        return apnsBuilder.setAps(apsBuilder.build()).build();
    }
    private AndroidConfig getAndroidConfig()
    {
        return AndroidConfig.builder()
                .setPriority(AndroidConfig.Priority.HIGH)
                .setNotification(AndroidNotification.builder()
                        .setSound("default")
                        .build())
                .build();
    }

    private void removeInvalidTokens(BatchResponse batchResponse, List<String> tokens)
    {
        if(batchResponse.getFailureCount()>0)
        {
            List<SendResponse> responses = batchResponse.getResponses();
            List<String> tokensToRemove = new ArrayList<>();
            for (int i =0; i<responses.size();i++)
            {
                if(!responses.get(i).isSuccessful())
                {
                    tokensToRemove.add(tokens.get(i));
                }
            }
            if (!tokensToRemove.isEmpty()) {
                userDeviceService.deleteUserDevicesByFcmTokens(tokensToRemove);
            }
        }
    }
}
