package com.example.ASM.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ASM.model.Role;

public interface RoleRepository extends JpaRepository<Role, String> {
    // String ở đây là kiểu dữ liệu của cột Id (ADMIN/USER)
}