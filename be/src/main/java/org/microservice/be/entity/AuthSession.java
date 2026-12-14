package org.microservice.be.entity;

import jakarta.persistence.*;
import lombok.*;
import org.microservice.be.Enum.AuthClientCode;
import org.microservice.be.Enum.RevokeReason;
import org.microservice.be.Enum.SessionStatus;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "auth_sessions",
        indexes = {
                @Index(
                        name = "idx_session_user_status",
                        columnList = "user_id, status"
                ),
                @Index(
                        name = "idx_session_login_at",
                        columnList = "user_id, login_at"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @Column(name = "session_token_hash",nullable = false,unique = true)
    private String sessionTokenHash;

    @Column(name = "device_id",length = 255)
    private String deviceId;

    @Column(name = "device_name",length = 255)
    private String deviceName;

    @Column(name = "ip_address",length = 45)
    private String ipAddress;

    @Column(name = "user_agent",length = 500)
    private String userAgent;

    @Enumerated(EnumType.STRING)
    @Column(name = "client_code",nullable = false,length = 30)
    private AuthClientCode clientCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    @Builder.Default
    private SessionStatus status = SessionStatus.ACTIVE;

    @Column(name = "login_at",nullable = false)
    private LocalDateTime loginAt;

    @Column(name = "last_activity_at")
    private LocalDateTime lastActivityAt;

    @Column(name = "expired_at")
    private LocalDateTime expiredAt;

    @Column(name = "revoked_at")
    private LocalDateTime revokedAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "revoke_reason", length = 50)
    private RevokeReason revokeReason;

    @PrePersist
    protected void onCreate(){
        if (loginAt == null) {
            loginAt = LocalDateTime.now();
        }

        if (lastActivityAt == null) {
            lastActivityAt = loginAt;
        }
    }
}
