package com.makin.base.servicecore.jwt;

import com.makin.base.servicecore.config.AppProperties;
import com.makin.base.servicecore.model.BaseUser;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    @InjectMocks
    private JwtService jwtService;
    private AppProperties appProperties;
    private BaseUser testUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        appProperties = new AppProperties();

        AppProperties.JwtConfig jwtConfig = new AppProperties.JwtConfig();
        jwtConfig.setSecret("MySuperSecretKeyMySuperSecretKey123");
        jwtConfig.setExpiration(3600000);
        jwtConfig.setRefreshExpiration(3600000);
        appProperties.setJwt(jwtConfig);

        jwtService = new JwtService(appProperties);

        testUser = BaseUser.builder()
                .id("user-123")
                .username("demoUser")
                .role("ROLE_ADMIN")
                .build();
    }

    @Test
    void jwtEncodeDecode() {
        String token = jwtService.generateToken(testUser,appProperties.getJwt().getExpiration());

        assertThat(token).isNotNull();

        Claims claims = jwtService.extractAllClaims(token);
        BaseUser extractedUser = jwtService.getBaseUser(claims);

        assertThat(extractedUser.getId()).isEqualTo(testUser.getId());
        assertThat(extractedUser.getRole()).isEqualTo(testUser.getRole());
    }
}