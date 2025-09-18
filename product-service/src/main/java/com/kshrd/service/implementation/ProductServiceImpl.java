package com.kshrd.service.implementation;

import com.kshrd.dto.request.ProductRequest;
import com.kshrd.exception.NotFoundException;
import com.kshrd.model.Product;
import com.kshrd.repository.ProductRepository;
import com.kshrd.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public Product createProduct(ProductRequest product) {
        Product entity = product.toEntity();
        return productRepository.save(entity);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Product not found"));
    }

    @Override
    public Product updateProduct(Long id, ProductRequest product) {
        Product entity = getProductById(id);
        entity.setName(product.getName());
        entity.setPrice(product.getPrice());
        return productRepository.save(entity);
    }

    @Override
    public void deleteProductById(Long id) {
        Product entity = getProductById(id);
        productRepository.delete(entity);
    }
}