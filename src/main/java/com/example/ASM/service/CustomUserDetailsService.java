package com.example.ASM.service;

import com.example.ASM.repository.AccountRepository;
import com.example.ASM.model.Account;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AccountRepository accountRepo; // Dùng Repository Hưng đã tạo

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Tìm Account trong Database theo Username
        Account account = accountRepo.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user: " + username));

        // 2. Lấy danh sách các quyền (Role) của User đó
        // Cấu trúc: Account -> Authorities -> Role -> Id (DIRE, STAF, CUST...)
        String[] roles = account.getAuthorities().stream()
                .map(authority -> authority.getRole().getId())
                .toArray(String[]::new);

        // 3. Trả về đối tượng User của Spring Security
        // {noop} để báo Spring rằng mật khẩu trong DB đang là văn bản thuần (không mã hóa)
        return User.withUsername(account.getUsername())
                .password("{noop}" + account.getPassword()) 
                .roles(roles)
                .build();
    }
}