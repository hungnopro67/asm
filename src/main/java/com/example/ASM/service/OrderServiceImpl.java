package com.example.ASM.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.ASM.model.Order;
import com.example.ASM.model.OrderDetail;
import com.example.ASM.repository.OrderDetailRepository;
import com.example.ASM.repository.OrderRepository;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    OrderRepository orderRepo;

    @Autowired
    OrderDetailRepository detailRepo;

    @Transactional
    @Override
    public Order create(Order order) {
        // 1. Lưu Order trước để lấy ID tự tăng từ SQL Server
        Order savedOrder = orderRepo.save(order);

        // 2. Kiểm tra và gán Order cho từng chi tiết trước khi lưu
        if (order.getOrderDetails() != null) {
            for (OrderDetail detail : order.getOrderDetails()) {
                detail.setOrder(savedOrder); // Gọi hàm setOrder của OrderDetail
            }
            detailRepo.saveAll(order.getOrderDetails());
        }

        return savedOrder;
    }

    @Override
    public List<Order> findByUsername(String username) {
        return orderRepo.findByUsername(username);
    }

    @Override
    public Order findById(Long id) {
        return orderRepo.findById(id).orElse(null);
    }
}