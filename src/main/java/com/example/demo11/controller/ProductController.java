package com.example.demo11.controller;

import com.example.demo11.model.Product;
import com.example.demo11.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    private ProductService productService;
    ProductController (ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/findAllProduct")
    public List<Product> findAllProduct(){
        return productService.getAllProducts();
    }

    @GetMapping("/findById/{id}")
    public Product findProductById(@PathVariable String id){
        return productService.getProductById(id);
    }

    @PostMapping("/addProduct")
    public Product addProduct( Product product){
        return productService.addProduct(product);
    }
}
