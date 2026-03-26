package com.example.ASM.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.ASM.model.Authority;

public interface AuthorityRepository extends JpaRepository<Authority, Integer> {
}