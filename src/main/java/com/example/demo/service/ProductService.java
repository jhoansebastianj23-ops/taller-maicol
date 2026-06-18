package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import java.util.List;

public class ProductService {

    private ProductRepository repository = new ProductRepository();

    public List<Product> getProducts() {
        return repository.getAll();
    }

    public void saveProduct(Product product) {
        repository.save(product);
    }
}