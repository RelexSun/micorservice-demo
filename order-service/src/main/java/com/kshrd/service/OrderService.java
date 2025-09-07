package com.kshrd.service;

import com.kshrd.dto.request.OrderRequest;
import com.kshrd.model.Order;

import java.util.List;

public interface OrderService {
    Order createOrder(OrderRequest order);
    List<Order> getAllOrders();
    Order getOrderById(Long id);
    Order updateOrder(Long id, OrderRequest order);
    void deleteOrderById(Long id);
}
