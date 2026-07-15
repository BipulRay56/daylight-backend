package com.daylight.auth.controller;

import com.daylight.auth.dto.LoginRequest;
import com.daylight.auth.dto.RegisterRequest;
import com.daylight.auth.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    ResponseEntity<RegisterRequest> register(@RequestBody RegisterRequest registerRequest){

        authService.registerUser(registerRequest);
        return ResponseEntity.ok(registerRequest);
    }

    @PostMapping("/login")
    ResponseEntity<LoginRequest> login(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(loginRequest);
    }

}
