package com.kshrd.service;

import com.kshrd.dto.request.OrderRequest;
import com.kshrd.dto.response.OrderResponse;
import com.kshrd.model.Order;

import java.util.List;

public interface OrderService {
    OrderResponse createOrder(OrderRequest order);
    List<OrderResponse> getAllOrders();
    OrderResponse getOrderById(Long id);
    OrderResponse updateOrder(Long id, OrderRequest order);
    void deleteOrderById(Long id);
}
