package com.example.AIMath.modules.userdevice.service;

import com.example.AIMath.modules.user.entity.User;
import com.example.AIMath.modules.user.repository.UserRepository;
import com.example.AIMath.modules.userdevice.dto.request.UserDeviceRegisterRequest;
import com.example.AIMath.modules.userdevice.entity.UserDevice;
import com.example.AIMath.modules.userdevice.repository.UserDeviceRepository;
import com.example.AIMath.shared.helper.HelperGetUser;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserDeviceService {
    UserDeviceRepository userDeviceRepository;
    HelperGetUser helperGetUser;

    public void registerDevice(UserDeviceRegisterRequest request)
    {
        User user = helperGetUser.getCurrentUser();
        UserDevice userDevice = userDeviceRepository.findByFcmToken(request.getFcmToken())
                .orElse(UserDevice.builder().fcmToken(request.getFcmToken()).build());
        userDevice.setUser(user);
        userDevice.setDeviceType(request.getDeviceType());
        userDeviceRepository.save(userDevice);
    }

    public List<UserDevice> getAllUserDevicesByUserIds(List<UUID> userIds)
    {
        return userDeviceRepository.findByUserIdIn(userIds);
    }
    @Transactional
    public void deleteUserDevicesByFcmTokens(List<String> fcmTokens)
    {
        userDeviceRepository.deleteByFcmTokenIn(fcmTokens);
    }
}


