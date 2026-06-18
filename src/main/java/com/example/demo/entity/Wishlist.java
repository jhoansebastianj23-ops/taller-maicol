package com.example.demo.entity;

public class Wishlist {

    private Long id;
    private Long productId;

    public Wishlist() {
    }

    public Wishlist(Long id, Long productId) {
        this.id = id;
        this.productId = productId;
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }
}