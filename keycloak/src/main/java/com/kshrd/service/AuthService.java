package com.kshrd.service;

import com.kshrd.dto.req.AuthRequest;
import com.kshrd.dto.req.UserRequest;
import com.kshrd.dto.res.AuthResponse;
import com.kshrd.dto.res.UserResponse;

public interface AuthService {
    UserResponse registerUser(UserRequest userRequest);

    AuthResponse loginUser(AuthRequest authRequest);
}
