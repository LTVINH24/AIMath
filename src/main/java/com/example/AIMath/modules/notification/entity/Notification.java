package com.example.AIMath.modules.notification.entity;
import com.example.AIMath.modules.user.entity.User;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "notifications")
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    User user;

    @Column(name="title", nullable = false)
    String title;

    @Column(name="body")
    String body;

    @Column(name="image_url")
    String imageUrl;

    @Column(name="type")
    String type;

    @Column(name="reference_id")
    Long referenceId;

    @Builder.Default
    @Column(name="is_read")
    Boolean isRead = false;

    @CreationTimestamp
    @Column(name="created_at", updatable = false)
    Instant createdAt;
}
