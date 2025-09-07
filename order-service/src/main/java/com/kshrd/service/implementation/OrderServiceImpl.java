package com.kshrd.service.implementation;

import com.kshrd.dto.request.OrderRequest;
import com.kshrd.model.Order;
import com.kshrd.repository.OrderRepository;
import com.kshrd.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    @Override
    public Order createOrder(OrderRequest order) {
        Order entity = order.toEntity();
        return orderRepository.save(entity);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    @Override
    public Order updateOrder(Long id, OrderRequest order) {
        Order entity = getOrderById(id);
        entity.setProductId(order.getProductId());
        entity.setQuantity(order.getQuantity());
        return orderRepository.save(entity);
    }

    @Override
    public void deleteOrderById(Long id) {
        Order entity = getOrderById(id);
        orderRepository.delete(entity);
    }
}
