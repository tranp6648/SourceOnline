package org.microservice.be.service;

import org.microservice.be.dto.response.auth.LoginResponse;
import org.springframework.security.oauth2.jwt.Jwt;

public interface IAuthService {

    LoginResponse login(Jwt jwt);
}
