package com.example.AIMath.modules.userdevice.entity;

import com.example.AIMath.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "user_devices")
public class UserDevice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @Column(name="fcm_token", nullable = false, unique = true)
    String fcmToken;

    @Column(name="device_type", nullable = false)
    String deviceType;

    @UpdateTimestamp
    @Column(name="last_updated", nullable = false)
    Instant lastUpdated;
}
