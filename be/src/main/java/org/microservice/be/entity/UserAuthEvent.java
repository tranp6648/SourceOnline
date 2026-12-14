package org.microservice.be.entity;

import jakarta.persistence.*;
import lombok.*;
import org.microservice.be.Enum.AuthClientCode;
import org.microservice.be.Enum.AuthEventType;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_auth_events",
        indexes = {
                @Index(
                        name = "idx_auth_event_user_created",
                        columnList = "user_id, created_at"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserAuthEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "session_id")
    private AuthSession session;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type",nullable = false,length = 50)
    private AuthEventType eventType;

    @Enumerated(EnumType.STRING)
    @Column(name = "client_code",length = 30)
    private AuthClientCode clientCode;

    @Column(name = "ip_address",length = 45)
    private String ipAddress;

    @Column(name = "device_name",length = 255)
    private String deviceName;

    @Column(length = 500)
    private String description;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
