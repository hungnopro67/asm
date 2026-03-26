package com.example.ASM.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.ASM.service.ShoppingCartService;

@Controller
@RequestMapping("cart")
public class CartController {
    @Autowired
    ShoppingCartService cart; // Tiêm Service vào để dùng

    // Hiển thị giỏ hàng
    @RequestMapping("view")
    public String view(Model model) {
        model.addAttribute("cart", cart);
        return "cart/view"; // Mở file view.html trong folder templates/cart
    }

   @RequestMapping("add/{id}")
public String add(@PathVariable("id") Integer id) {
    cart.add(id);
    // Quay lại trang danh sách sản phẩm để khách mua tiếp
    return "redirect:/product/list"; 
}

    // Xóa một món
    @RequestMapping("remove/{id}")
    public String remove(@PathVariable("id") Integer id) {
        cart.remove(id);
        return "redirect:/cart/view";
    }

    // Cập nhật số lượng
    @RequestMapping("update/{id}")
    public String update(@PathVariable("id") Integer id, @RequestParam("qty") int qty) {
        cart.update(id, qty);
        return "redirect:/cart/view";
    }

    // Xóa sạch giỏ hàng
    @RequestMapping("clear")
    public String clear() {
        cart.clear();
        return "redirect:/cart/view";
    }
}