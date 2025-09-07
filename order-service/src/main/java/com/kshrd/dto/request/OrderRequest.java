package com.kshrd.dto.request;

import com.kshrd.model.Order;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequest {
    private int quantity;
    private Long userId;
    private Long productId;

    public Order toEntity() {
        return Order.builder()
                .quantity(quantity)
                .userId(this.userId)
                .productId(this.productId)
                .build();
    }
}
