package com.makin.services.hotelservice.web.rest;

import com.makin.services.hotelservice.model.req.LoginReq;
import com.makin.services.hotelservice.service.AuthService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService jwtService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@Valid @RequestBody LoginReq request) {
        return ResponseEntity.ok(jwtService.authenticateAndGenerateTokens(
                request.getUsername(), request.getPassword()));
    }
}
