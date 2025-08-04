package com.makin.base.servicecore.security;

import com.makin.base.servicecore.model.BaseUser;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collections;
import java.util.List;

public class BaseUserAuthenticationConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {
        String id = jwt.getClaim("id");
        String username = jwt.getSubject();
        String role = jwt.getClaim("roles");

        List<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority(role.startsWith("ROLE_") ? role : "ROLE_" + role)
        );

        BaseUser baseUser = new BaseUser(id, username, role);

        return new UsernamePasswordAuthenticationToken(baseUser, jwt.getTokenValue(), authorities);
    }
}