package com.spring.billingsoftware.service;

import com.spring.billingsoftware.exception.ResourceNotFoundException;
import com.spring.billingsoftware.model.Product;
import com.spring.billingsoftware.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product addProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(int id) {
        Product product = repository.findById(id);
        if (product == null) {
            throw new ResourceNotFoundException("Product with ID " + id + " not found");
        }
        return product;
    }

    public Product updateProduct(int id, Product product) {
        Product existing = repository.findById(id);
        if (existing == null) return null;

        existing.setPrice(product.getPrice());
        existing.setStockQuantity(product.getStockQuantity());
        return repository.update(existing);
    }

    public boolean deleteProduct(int id) {
        return repository.deleteById(id);
    }
}