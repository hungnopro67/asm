package com.example.ASM.controller;

import java.util.Date;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.ASM.model.*;
import com.example.ASM.repository.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class OrderController {

    @Autowired private OrderRepository orderRepository;
    @Autowired private OrderDetailRepository orderDetailRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private AccountRepository accountRepository;
    @Autowired private HttpServletRequest request;

    // 1. Mở trang thanh toán
    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model) {
        // Lấy giỏ hàng từ session (Giả sử bạn lưu cart là một Map<Integer, Integer>)
        Map<Integer, Integer> cartItems = (Map<Integer, Integer>) session.getAttribute("cart_session_key"); 
        
        // Lưu ý: Nếu bạn dùng ShoppingCartService thì lấy totalAmount từ đó
        // Ở đây mình tính tạm dựa trên cart truyền vào để checkout.html nhận được
        double total = 0; 
        // ... (Code tính tổng tiền từ Repository dựa trên ID sản phẩm) ...

        // Truyền biến totalAmount để checkout.html không bị lỗi
        model.addAttribute("totalAmount", total);
        
        // Truyền object cart để khớp với th:text="${cart.amount}" trong HTML của bạn
        model.addAttribute("cart", Map.of("amount", total)); 

        return "cart/checkout"; 
    }

    // 2. Xử lý khi nhấn nút "XÁC NHẬN ĐẶT HÀNG"
    @PostMapping("/checkout") 
    public String processCheckout(
            @RequestParam("address") String address,
            @RequestParam("phone") String phone,
            @RequestParam("fullname") String fullname, // Nhận thêm fullname từ form
            HttpSession session) {
        
        try {
            // Lưu đơn hàng vào Database
            Order order = new Order();
            order.setAddress(address);
            order.setCreateDate(new Date());
            
            String username = request.getRemoteUser();
            if (username != null) {
                order.setAccount(accountRepository.findById(username).orElse(null));
            }
            
            Order savedOrder = orderRepository.save(order);
            
            // Lưu chi tiết (OrderDetail)...
            // ... (Code loop qua giỏ hàng để lưu từng món) ...

            session.removeAttribute("cart"); // Xóa giỏ hàng sau khi đặt xong
            return "redirect:/order/success";
            
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/checkout?error=true";
        }
    }

    // 3. Trang đặt hàng thành công
    @GetMapping("/order/success")
    public String orderSuccess() {
        return "cart/success"; 
    }
}