package com.daylight.auth.controller;

import com.daylight.auth.dto.LoginRequest;
import com.daylight.auth.dto.RegisterRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @PostMapping("/register")
    ResponseEntity<RegisterRequest> register(@RequestBody RegisterRequest registerRequest){
        return ResponseEntity.ok(registerRequest);
    }

    @PostMapping("/login")
    ResponseEntity<LoginRequest> login(@RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(loginRequest);
    }

}
