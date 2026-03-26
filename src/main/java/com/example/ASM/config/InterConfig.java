package com.example.ASM.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import com.example.ASM.interceptor.GlobalInterceptor;

@Configuration
public class InterConfig implements WebMvcConfigurer {
    @Autowired GlobalInterceptor global;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Đăng ký cho nó chạy trên toàn bộ hệ thống
        registry.addInterceptor(global).addPathPatterns("/**");
    }
}