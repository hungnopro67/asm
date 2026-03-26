package com.example.ASM.service;

import java.util.List;
import com.example.ASM.model.Order;

public interface OrderService {
    Order create(Order order);
    Order findById(Long id);
    List<Order> findByUsername(String username);
}