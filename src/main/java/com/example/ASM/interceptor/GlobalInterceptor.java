package com.example.ASM.interceptor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.example.ASM.service.ShoppingCartService;

@Component
public class GlobalInterceptor implements HandlerInterceptor {

    @Autowired
    ShoppingCartService cart; // Tiêm service vào đây để lấy số lượng thật

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        if (modelAndView != null) {
            // Lấy tổng số lượng trực tiếp từ Service (hàm getCount() bạn đã viết)
            int total = cart.getCount(); 
            
            // Bơm vào Model để Header dùng được
            modelAndView.addObject("cartCount", total);
            
            // Dòng này để kiểm tra ở Console, nếu hiện số > 0 là thành công
            System.out.println(">>> Header hien tai co: " + total + " mon hang");
        }
    }
}