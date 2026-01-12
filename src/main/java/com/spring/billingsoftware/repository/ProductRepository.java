package com.spring.billingsoftware.repository;

import com.spring.billingsoftware.model.Product;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductRepository {
    private final List<Product> list = new ArrayList<>();
    private int nextId = 1;

    public Product save(Product product) {
        product.setId(nextId++);
        list.add(product);
        return product;
    }

    public List<Product> findAll() {
        return list;
    }

    public Product findById(int id) {
        return list.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Product update(Product product) {
        Product existing = findById(product.getId());
        if (existing != null) {
            existing.setPrice(product.getPrice());
            existing.setStockQuantity(product.getStockQuantity());
            return existing;
        }
        return null;
    }

    public boolean deleteById(int id) {
        return list.removeIf(p -> p.getId() == id);
    }
}