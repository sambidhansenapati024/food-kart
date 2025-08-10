package com.example.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.OrderItem;
import com.example.demo.entity.ServiceResponse;
import com.example.demo.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public ServiceResponse<?> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    public ServiceResponse<?> placeOrder(@RequestBody OrderItem orderItem) {
        return orderService.placeOrder(orderItem);
    }
}
