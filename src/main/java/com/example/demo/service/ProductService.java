package com.example.demo.service;

import com.example.demo.entities.Product;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    List<Product> findAll();
    Optional<Product> findById(Long id);
    public Product createProduct(Product product);
    List<Product> findByNameContaining(String name);
    List<Product> findLowStockProducts();
    Product addStock(Long productId, Integer quantity);
    Product removeStock(Long productId, Integer quantity);
}
