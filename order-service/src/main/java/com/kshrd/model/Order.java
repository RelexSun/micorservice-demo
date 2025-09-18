package com.kshrd.model;

import com.kshrd.dto.response.OrderResponse;
import com.kshrd.dto.response.UserResponse;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;
    private Long productId;
    private Long userId;

    public OrderResponse toResponse(UserResponse userResponse) {
        return OrderResponse.builder()
                .id(this.id)
                .quantity(this.quantity)
                .productId(this.productId)
                .user(userResponse)
                .build();
    }
}
