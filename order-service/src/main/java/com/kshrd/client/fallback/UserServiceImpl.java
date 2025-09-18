package com.kshrd.client.fallback;

import com.kshrd.client.UserServiceClient;
import com.kshrd.dto.response.UserResponse;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl {
    private final UserServiceClient userServiceClient;

    @Retry(name = "user-service")
    public UserResponse getUserById(Long id) {
        System.out.println("running");
        return userServiceClient.getUserById(id);
    }

    public Optional<UserResponse> userFallback(Long id) {
        // Return a dummy user or empty response
        return Optional.of(UserResponse.builder()
                .id(id)
                .name("Unknown User (fallback)")
                .email("unavailable@fallback.com")
                .build());
    }
}
