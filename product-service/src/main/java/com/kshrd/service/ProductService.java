package com.kshrd.service;

import com.kshrd.dto.request.ProductRequest;
import com.kshrd.model.Product;

import java.util.List;

public interface ProductService {
    Product createProduct(ProductRequest product);
    List<Product> getAllProducts();
    Product getProductById(Long id);
    Product updateProduct(Long id, ProductRequest product);
    void deleteProductById(Long id);
}
