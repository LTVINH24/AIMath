package com.example.AIMath.modules.userdevice.repository;
import com.example.AIMath.modules.userdevice.entity.UserDevice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserDeviceRepository extends JpaRepository<UserDevice, Long>
{
    Optional<UserDevice> findByFcmToken(String fcmToken);
    List<UserDevice> findByUserIdIn(List<UUID> userIds);
    void deleteByFcmTokenIn(List<String> fcmToken);
}
