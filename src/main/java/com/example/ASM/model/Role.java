package com.example.ASM.model;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@SuppressWarnings("serial")
@Data
@Entity
@Table(name = "Roles")
public class Role implements Serializable {
    @Id
    private String id;
    private String name;

    // Quan hệ 1-N: Một vai trò (ADMIN/USER) có thể gán cho nhiều bản ghi phân quyền
    @JsonIgnore
    @OneToMany(mappedBy = "role")
    List<Authority> authorities;
    // --- HÀM GETTER VIẾT TAY ĐỂ HẾT LỖI ĐỎ Ở USER SERVICE ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
