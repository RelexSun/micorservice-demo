package com.kshrd.controller;

import com.kshrd.dto.UserDto;
import com.kshrd.dto.req.AuthRequest;
import com.kshrd.dto.req.UserRequest;
import com.kshrd.dto.res.AuthResponse;
import com.kshrd.dto.res.UserResponse;
import com.kshrd.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auths")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(UserRequest userRequest) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(userRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginUser(AuthRequest authRequest) {
        return ResponseEntity.ok().body(authService.loginUser(authRequest));
    }

}
