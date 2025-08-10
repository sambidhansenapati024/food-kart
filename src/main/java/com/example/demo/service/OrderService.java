package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.OrderItem;
import com.example.demo.entity.ServiceResponse;
import com.example.demo.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepo;

    public ServiceResponse<List<OrderItem>> getAllOrders() {
        return ServiceResponse.success(orderRepo.findAll(), "Orders fetched");
    }

    public ServiceResponse<OrderItem> placeOrder(OrderItem orderItem) {
        return ServiceResponse.success(orderRepo.save(orderItem), "Order placed");
    }
}