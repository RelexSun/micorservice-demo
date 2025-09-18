package com.kshrd.service.implementation;

import com.kshrd.client.UserServiceClient;
import com.kshrd.client.fallback.UserServiceImpl;
import com.kshrd.dto.request.OrderRequest;
import com.kshrd.dto.response.OrderResponse;
import com.kshrd.dto.response.UserResponse;
import com.kshrd.exception.NotFoundException;
import com.kshrd.model.Order;
import com.kshrd.repository.OrderRepository;
import com.kshrd.service.OrderService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserServiceImpl userService;

    public Order findById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found"));
    }

    // Fallback for createOrder
    public OrderResponse getUserFallback(OrderRequest order, Throwable ex) {
        return OrderResponse.builder()
                .id(0L)
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .user(UserResponse.builder()
                        .id(order.getUserId())
                        .name("Unknown User (fallback)")
                        .email("unavailable@fallback.com")
                        .build())
                .build();
    }

    // Fallback for getOrderById
    public OrderResponse getUserFallback(Long id, Throwable ex) {
        Order order = findById(id);
        return order.toResponse(UserResponse.builder()
                .id(order.getUserId())
                .name("Unknown User (fallback)")
                .email("unavailable@fallback.com")
                .build());
    }

    // Fallback for updateOrder
    public OrderResponse getUserFallback(Long id, OrderRequest order, Throwable ex) {
        return OrderResponse.builder()
                .id(id)
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .user(UserResponse.builder()
                        .id(order.getUserId())
                        .name("Unknown User (fallback)")
                        .email("unavailable@fallback.com")
                        .build())
                .build();
    }

    @CircuitBreaker(name = "user-service", fallbackMethod = "getUserFallback")
    @Override
    public OrderResponse createOrder(OrderRequest order) {
        UserResponse userResponse = userService.getUserById(order.getUserId());
        Order entity = order.toEntity();
        return orderRepository.save(entity).toResponse(userResponse);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(order -> {
                    UserResponse userResponse = userService.getUserById(order.getUserId());
                    return order.toResponse(userResponse);
                })
                .toList();
    }

    @CircuitBreaker(name = "user-service", fallbackMethod = "getUserFallback")
    @Override
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found"));
        UserResponse userResponse = userService.getUserById(order.getUserId());
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found")).toResponse(userResponse);
    }

    @CircuitBreaker(name = "user-service", fallbackMethod = "getUserFallback")
    @Override
    public OrderResponse updateOrder(Long id, OrderRequest order) {
        Order entity = findById(id);
        UserResponse userResponse = userService.getUserById(order.getUserId());
        entity.setProductId(order.getProductId());
        entity.setQuantity(order.getQuantity());

        return orderRepository.save(entity).toResponse(userResponse);
    }

    @Override
    public void deleteOrderById(Long id) {
        Order entity = findById(id);
        orderRepository.delete(entity);
    }
}
