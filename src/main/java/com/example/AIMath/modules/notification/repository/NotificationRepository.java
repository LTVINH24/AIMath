package com.example.AIMath.modules.notification.repository;

import com.example.AIMath.modules.notification.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

}
