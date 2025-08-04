package com.makin.base.servicecore.config;


import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "app")
public class AppProperties {

    private JwtConfig jwt;

    @Data
    public static class JwtConfig {
        private String secret;
        private long expiration;
        private long refreshExpiration;
    }
}
