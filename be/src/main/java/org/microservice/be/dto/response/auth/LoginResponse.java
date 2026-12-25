package org.microservice.be.dto.response.auth;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class LoginResponse {

    private Long userId;

    private String keycloakUserId;

    private String email;

    private String fullName;

    private List<String> roles;

    private String accessToken;

    private String sessionStatus;
}
