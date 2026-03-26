package com.example.ASM.model;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Products") // Khớp với CREATE TABLE Products
public class Product implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    private String name;
    private String image;
    private Double price;
    
    @Column(name = "Createdate")
    @Temporal(TemporalType.DATE)
    private Date createDate = new Date();
    
    private Boolean available;

    // PHẦN BẠN CẦN SỬA ĐÂY:
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CategoryId") // Khớp 100% với tên cột CategoryId trong SQL
    private Category category;
    // --- COPY ĐOẠN GETTER/SETTER DƯỚI ĐÂY ---
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Date getCreateDate() { return createDate; }
    public void setCreateDate(Date createDate) { this.createDate = createDate; }

    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}