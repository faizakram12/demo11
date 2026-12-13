package com.example.demo11.service;

import com.example.demo11.model.Product;
import com.example.demo11.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProductRepository productRepository;
    ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(String id) {
        return productRepository.getByProductId(id);
    }

    public Product addProduct(Product product) {
        return productRepository.save(product);
    }
}
