package com.example.ASM.controller;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.example.ASM.model.Product;
import com.example.ASM.repository.ProductRepository;

@Controller
public class ProductController {

    @Autowired
    ProductRepository pRepo;

    @RequestMapping("/product/list")
    public String list(Model model, @RequestParam(value = "cid", required = false) Optional<String> cid) {
        List<Product> list;
        if (cid.isPresent()) {
            // Lọc theo mã danh mục (C001, C002...)
            list = pRepo.findByCategoryId(cid.get());
        } else {
            // Lấy toàn bộ sản phẩm nếu không có cid
            list = pRepo.findAll();
        }
        // Truyền danh sách sang HTML với tên "items"
        model.addAttribute("items", list);
        return "product/list"; 
    }

    @RequestMapping("/product/detail/{id}")
    public String detail(Model model, @PathVariable("id") Integer id) {
        // Lấy 1 sản phẩm duy nhất
        Product item = pRepo.findById(id).orElse(null);
        model.addAttribute("item", item);
        return "product/detail"; 
    }
}