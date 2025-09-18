package com.kshrd.dto.response;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderResponse {
    private Long id;
    private int quantity;
    private Long productId;
    private UserResponse user;
}
