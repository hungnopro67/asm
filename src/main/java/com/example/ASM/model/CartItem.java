package com.example.ASM.model;


public class CartItem {
    private Integer id;
    private String name;
    private double price;
    private int qty = 1;
    private String image;

    public CartItem() {}
    public CartItem(Integer id, String name, double price, int qty, String image) {
        this.id = id; this.name = name; this.price = price; this.qty = qty; this.image = image;
    }

    // Getter và Setter tay
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}