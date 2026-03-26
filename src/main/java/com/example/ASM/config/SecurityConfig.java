package com.example.ASM.config; // Hưng nhớ sửa lại đúng package của mình (com.example.ASM)

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Khai báo bộ mã hóa mật khẩu
//   @Bean
//    public BCryptPasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();
//    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        
        // 1. Tắt CSRF để API Giỏ hàng không bị chặn
        http.csrf(csrf -> csrf.disable());

        // 2. Cấu hình phân quyền đường dẫn
        http.authorizeHttpRequests(auth -> auth
            // Bắt buộc đăng nhập mới được vào các trang này
            .requestMatchers("/checkout", "/order/**", "/tai-khoan/**").authenticated()
            // Bắt buộc có quyền ADMIN (hoặc DIRE) mới được vào trang quản trị
            .requestMatchers("/admin/**").hasAnyRole("ADMIN", "DIRE")
            // Các đường dẫn khác (trang chủ, xem sản phẩm, giỏ hàng) ai cũng được vào
            .anyRequest().permitAll() 
        );

        // 3. Cấu hình Form Đăng nhập
        http.formLogin(form -> form
            .loginPage("/login") // Đường dẫn đến trang giao diện đăng nhập của bạn
            .loginProcessingUrl("/login") // URL khi form submit (Spring Security tự xử lý)
            .defaultSuccessUrl("/", false) // Đăng nhập thành công -> Về trang chủ
            .failureUrl("/login?error=true") // Đăng nhập sai -> Về lại trang login báo lỗi
        );

        // 4. Cấu hình Đăng xuất
        http.logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/") // Đăng xuất xong về trang chủ
        );

        return http.build();
    }

}