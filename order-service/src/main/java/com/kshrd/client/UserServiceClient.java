package com.kshrd.client;

import com.kshrd.dto.response.UserResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Optional;

@FeignClient(
        name = "user-service",              // service name in Eureka/Consul
        path = "/api/v1/users"             // base path
//        fallback = UserServiceFallback.class // fallback class
)
public interface UserServiceClient {
    @GetMapping("/{id}")
    UserResponse getUserById(@PathVariable("id") Long id);
}
