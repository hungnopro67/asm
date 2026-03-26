package com.example.ASM.service;

import com.example.ASM.model.Product;
import com.example.ASM.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    @Autowired 
    ProductRepository pRepo;

    public List<Product> findAll() {
        return pRepo.findAll();
    }

    public Product findById(Integer id) {
        // Tìm sản phẩm theo ID, nếu không thấy thì trả về null
        return pRepo.findById(id).orElse(null);
    }

    public List<Product> findByCategoryId(String cid) {
        return pRepo.findByCategoryId(cid);
    }
}