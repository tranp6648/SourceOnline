package org.microservice.be.controller;

import lombok.RequiredArgsConstructor;
import org.microservice.be.dto.response.BaseResponse;
import org.microservice.be.dto.response.auth.LoginResponse;
import org.microservice.be.service.IAuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final IAuthService service;

    @PostMapping("/login")
    public ResponseEntity<BaseResponse<LoginResponse>>login(
            @AuthenticationPrincipal Jwt jwt
            ){
        return ResponseEntity.ok(
                BaseResponse.success("Đăng nhập thành công",
                        service.login(jwt))
        );
    }
}
