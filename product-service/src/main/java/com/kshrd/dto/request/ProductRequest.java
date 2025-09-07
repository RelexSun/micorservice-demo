package com.kshrd.dto.request;
import com.kshrd.model.Product;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductRequest {
    private String name;
    private double price;

    public Product toEntity() {
        return Product.builder()
                .name(name)
                .price(price)
                .build();
    }
}
