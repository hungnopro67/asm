package com.example.ASM.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ASM.model.OrderDetail;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    // Truy vấn các món hàng thuộc về một mã đơn hàng cụ thể
    List<OrderDetail> findByOrderId(Long orderId);
}