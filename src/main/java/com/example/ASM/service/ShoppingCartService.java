package com.example.ASM.service;

import java.util.Collection;
import com.example.ASM.model.CartItem;

public interface ShoppingCartService {
    void add(Integer id);           // Thêm vào giỏ
    void remove(Integer id);        // Xóa món hàng
    void update(Integer id, int qty); // Cập nhật số lượng
    void clear();                   // Xóa sạch giỏ
    Collection<CartItem> getItems(); // Lấy danh sách món trong giỏ
    int getCount();                 // Tổng số lượng
    double getAmount();             // Tổng tiền đơn hàng
}