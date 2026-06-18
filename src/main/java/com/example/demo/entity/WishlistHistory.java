package com.example.demo.entity;

public class WishlistHistory {

    private Long id;
    private Long productId;

    public WishlistHistory() {}

    public WishlistHistory(Long id, Long productId) {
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