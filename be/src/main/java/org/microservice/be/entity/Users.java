package org.microservice.be.entity;

import jakarta.persistence.*;
import lombok.*;
import org.microservice.be.Enum.UserRole;
import org.microservice.be.Enum.UserStatus;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_users_email",columnNames = "email")
        },
        indexes = {
                @Index(name = "idx_user_role",columnList = "role"),
                @Index(name = "idx_users_status", columnList = "status")
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "email",nullable = false,unique = true,length = 255)
    private String email;

    @Column(name = "full_name",length = 150)
    private String fullName;

    // Đường dẫn ảnh đại diện
    @Column(name = "avatar_url", length = 500)
    private String avatarUrl;

    // Vai trò: STUDENT, TEACHER, ADMIN
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 30)
    private UserRole role;

    // Trạng thái tài khoản: ACTIVE, INACTIVE, PENDING
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private UserStatus status;

    // Trạng thái xác thực email
    // false: chưa xác thực, true: đã xác thực
    @Column(name = "email_verified", nullable = false)
    private Boolean emailVerified;

    // Tài khoản có bị Admin khóa hay không
    @Column(name = "is_locked", nullable = false)
    private Boolean locked;

    // Thời điểm kết thúc khóa tạm thời do đăng nhập sai mật khẩu
    @Column(name = "locked_until")
    private LocalDateTime lockedUntil;

    // Thời điểm đăng nhập thành công gần nhất
    @Column(name = "last_login_at")
    private LocalDateTime lastLoginAt;

    // Thời điểm tạo tài khoản
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    // Thời điểm cập nhật tài khoản gần nhất
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        LocalDateTime now = LocalDateTime.now();

        if (createdAt == null) {
            createdAt = now;
        }

        if (updatedAt == null) {
            updatedAt = now;
        }

        if (status == null) {
            status = UserStatus.PENDING;
        }

        if (emailVerified == null) {
            emailVerified = false;
        }

        if (locked == null) {
            locked = false;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
