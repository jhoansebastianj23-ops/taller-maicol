package com.example.demo.repository;

import com.example.demo.entity.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private List<Product> products = new ArrayList<>();

    public List<Product> getAll() {
        return products;
    }

    public void save(Product product) {
        products.add(product);
    }
}