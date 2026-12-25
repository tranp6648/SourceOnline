package org.microservice.be.service.impl;

import lombok.RequiredArgsConstructor;
import org.microservice.be.dto.response.auth.LoginResponse;
import org.microservice.be.entity.User;
import org.microservice.be.repository.UserRepository;
import org.microservice.be.service.IAuthService;
import org.springframework.http.HttpStatus;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements IAuthService {
    private final UserRepository userRepository;
    @Override
    public LoginResponse login(Jwt jwt) {
        String keycloakUserId = jwt.getSubject();

        User user = userRepository
                .findByKeycloakUserId(keycloakUserId)
                .orElseThrow(()->new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Tài khoản chưa được liên kết với hệ thống"
                ));
        if(!user.getEmailVerified()){
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Tài khoản chưa xác minh email"
            );
        }

        if(user.getAccountStatus()!=null
        && !user.getAccountStatus().name().equals("ACTIVE")){
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Tài khoản đã bị khóa hoặc không hoạt động"
            );
        }
        List<String> roles = user.getUserRoles()
                .stream()
                .map(userRole -> userRole.getRole().getCode())
                .distinct()
                .toList();
        return LoginResponse.builder()
                .userId(user.getId())
                .keycloakUserId(keycloakUserId)
                .email(user.getEmail())
                .fullName(user.getFullName())
                .roles(roles)
                .accessToken(jwt.getTokenValue())
                .sessionStatus("AUTHENTICATED")
                .build();
    }
}
