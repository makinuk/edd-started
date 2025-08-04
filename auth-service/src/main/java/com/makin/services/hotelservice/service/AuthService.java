package com.makin.services.hotelservice.service;

import com.makin.base.servicecore.config.AppProperties;
import com.makin.base.servicecore.jwt.JwtService;
import com.makin.base.servicecore.model.BaseUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtService jwtService;
    private final AppProperties appProperties;


    private BaseUser validateCredentials(String username, String password) {

        List<BaseUser> users = List.of(
                new BaseUser("USR-1", "user1", "ROLE_USER"),
                new BaseUser("USR-2", "user2", "ROLE_USER"),
                new BaseUser("ADM-1", "admin", "ROLE_ADMIN")
        );

        return users.stream()
                .filter(u -> u.getUsername().equals(username) && "1234".equals(password))
                .findFirst()
                .orElseThrow(() -> new AccessDeniedException("Invalid username or password"));
    }

    public Map<String, String> authenticateAndGenerateTokens(String username, String password) {

        BaseUser user = validateCredentials(username, password);

        String accessToken = jwtService.generateToken(user, appProperties.getJwt().getExpiration());
        String refreshToken = jwtService.generateToken(user, appProperties.getJwt().getRefreshExpiration());

        return Map.of(
                "access_token", accessToken,
                "refresh_token", refreshToken
        );
    }
}
