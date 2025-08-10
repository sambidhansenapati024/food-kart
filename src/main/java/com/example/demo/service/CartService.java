package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.CartItem;
import com.example.demo.entity.ServiceResponse;
import com.example.demo.repository.CartRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepo;

    public ServiceResponse<List<CartItem>> getAllCartItems() {
        return ServiceResponse.success(cartRepo.findAll(), "Cart fetched");
    }

    public ServiceResponse<CartItem> addToCart(CartItem item) {
        return ServiceResponse.success(cartRepo.save(item), "Item added to cart");
    }
}
