package com.example.AIMath.modules.userdevice.repository;
import com.example.AIMath.modules.userdevice.entity.UserDevice;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserDeviceRepository extends JpaRepository<UserDevice, Long>
{
    Optional<UserDevice> findByFcmToken(String fcmToken);
}
