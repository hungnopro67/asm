package com.example.ASM.service;

import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;
import com.example.ASM.model.CartItem;
import com.example.ASM.model.Product;
import com.example.ASM.repository.ProductRepository;

@SessionScope 
@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {
    @Autowired
    ProductRepository pRepo;

    Map<Integer, CartItem> map = new HashMap<>();

    @Override
    public void add(Integer id) {
        CartItem item = map.get(id);
        if (item == null) {
            Product p = pRepo.findById(id).orElse(null);
            if (p != null) {
                item = new CartItem(p.getId(), p.getName(), p.getPrice(), 1, p.getImage());
                map.put(id, item);
            }
        } else {
            item.setQty(item.getQty() + 1);
        }
    }

    @Override public void remove(Integer id) { map.remove(id); }
    @Override public void update(Integer id, int qty) { if(map.get(id) != null) map.get(id).setQty(qty); }
    @Override public void clear() { map.clear(); }
    @Override public Collection<CartItem> getItems() { return map.values(); }
    @Override public int getCount() { return map.values().stream().mapToInt(i -> i.getQty()).sum(); }
    @Override public double getAmount() { return map.values().stream().mapToDouble(i -> i.getPrice() * i.getQty()).sum(); }
}