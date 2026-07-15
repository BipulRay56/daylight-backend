package com.daylight.auth.service;

import com.daylight.auth.dto.RegisterRequest;
import com.daylight.auth.entity.User;
import com.daylight.auth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

   public ResponseEntity<String> registerUser(RegisterRequest registerRequest){
        User user=new User();
        user.setName(registerRequest.getName());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(registerRequest.getPassword());
        userRepository.save(user);
        return ResponseEntity.ok("user created");
    }
}
