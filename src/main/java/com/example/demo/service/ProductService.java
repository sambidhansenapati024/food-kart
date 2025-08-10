package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.entity.ServiceResponse;
import com.example.demo.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {
	
	 private final ProductRepository productRepo;

	    public ServiceResponse<List<Product>> getAllProducts() {
	        return ServiceResponse.success(productRepo.findAll(), "All products fetched");
	    }

	    public ServiceResponse<List<Product>> searchProduct(String query) {
	        return ServiceResponse.success(productRepo.findByNameContainingIgnoreCase(query), "Search result");
	    }

	    public ServiceResponse<Product> getProductById(Long id) {
	        Optional<Product> product = productRepo.findById(id);
	        return product.map(p -> ServiceResponse.success(p, "Product found"))
	                      .orElseGet(() -> ServiceResponse.failure("Product not found"));
	    }

	    public ServiceResponse<Product> saveProduct(Product product) {
	        return ServiceResponse.success(productRepo.save(product), "Product saved");
	    }

}
