package com.example.ASM.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ASM.model.Account;

public interface AccountRepository extends JpaRepository<Account, String> {
    // JpaRepository đã có sẵn các hàm save(), findById(), delete()...
    // String ở đây chính là kiểu dữ liệu của Username (Khóa chính).
}