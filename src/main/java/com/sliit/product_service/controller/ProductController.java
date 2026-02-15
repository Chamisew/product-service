package com.sliit.product_service.controller;

import com.sliit.product_service.entity.product;
import com.sliit.product_service.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    // POST - Create product
    @PostMapping
    public product createProduct(@RequestBody product product) {
        return repository.save(product);
    }

    // GET - Get all products
    @GetMapping
    public List<product> getAllProducts() {
        return repository.findAll();
    }

    // GET - Get product by ID
    @GetMapping("/{id}")
    public product getProductById(@PathVariable Long id) {
        return repository.findById(id).orElse(null);
    }

    // DELETE - Delete product
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
