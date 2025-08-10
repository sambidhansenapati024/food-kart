package com.example.demo.controller;

import java.io.IOException;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.Product;
import com.example.demo.entity.ServiceResponse;
import com.example.demo.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @GetMapping
    public ServiceResponse<?> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/search")
    public ServiceResponse<?> search(@RequestParam String query) {
        return productService.searchProduct(query);
    }

    @GetMapping("/{id}")
    public ServiceResponse<?> getById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public ServiceResponse<?> addProduct(@RequestParam String name,
                                         @RequestParam String description,
                                         @RequestParam double price,
                                         @RequestParam MultipartFile image) throws IOException {
        Product p = new Product();
        p.setName(name);
        p.setDescription(description);
        p.setPrice(price);
        p.setImage(image.getBytes());

        return productService.saveProduct(p);
    }
}
