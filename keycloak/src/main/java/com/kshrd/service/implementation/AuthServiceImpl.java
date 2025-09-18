package com.kshrd.service.implementation;

import com.kshrd.dto.req.AuthRequest;
import com.kshrd.dto.req.UserRequest;
import com.kshrd.dto.res.AuthResponse;
import com.kshrd.dto.res.UserResponse;
import com.kshrd.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    WebClient client = WebClient.create("http://localhost:8080");


    @Override
    public UserResponse registerUser(UserRequest userRequest) {
        return null;
    }

    @Override
    public AuthResponse loginUser(AuthRequest authRequest) {
        return null;
    }
}
