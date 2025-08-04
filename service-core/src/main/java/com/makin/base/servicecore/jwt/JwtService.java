package com.makin.base.servicecore.jwt;

import com.makin.base.servicecore.config.AppProperties;
import com.makin.base.servicecore.exception.BusinessException;
import com.makin.base.servicecore.model.BaseUser;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;


@RequiredArgsConstructor
public class JwtService {

    private final AppProperties appProperties;

    public SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(appProperties.getJwt().getSecret().getBytes());
    }

    public Map<String, String> refreshAccessToken(String refreshToken) {
        Claims claims = extractAllClaims(refreshToken);
        BaseUser user = getBaseUser(claims);
        return Map.of(
                "access_token", generateToken(user, appProperties.getJwt().getExpiration()),
                "refresh_token", generateToken(user, appProperties.getJwt().getRefreshExpiration()));
    }

    public BaseUser getBaseUser(Claims claims) {
        String id = claims.get("id", String.class);
        String username = claims.get("username", String.class);
        String role = claims.get("roles", String.class);

        if (id == null || username == null || role == null) {
            throw new BusinessException("Unknow User");
        }

        return new BaseUser(id, username, role);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(appProperties.getJwt().getSecret().getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String generateToken(BaseUser user, long expirationMs) {
        return Jwts.builder()
                .setSubject(user.getUsername())
                .claim("id", user.getId())
                .claim("username", user.getUsername())
                .claim("roles", user.getRole())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + expirationMs))
                .signWith(Keys.hmacShaKeyFor(appProperties.getJwt().getSecret().getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }


    public Claims validateToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
