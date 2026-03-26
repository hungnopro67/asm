package com.example.ASM.model;

import java.io.Serializable;
import java.util.List;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Categories")
public class Category implements Serializable {
    @Id
    private String id; // Khớp với CHAR(4) trong SQL
    private String name;

    @OneToMany(mappedBy = "category")
    private List<Product> products;
}